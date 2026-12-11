package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import android.util.LongSparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public class an extends ReplacementSpan {
    private static boolean lockPositionChanging;
    private boolean animateChanges;
    public int cacheType;
    public TLRPC.Document document;
    public String documentAbsolutePath;
    public long documentId;
    public String emoji;
    public float extraScale;
    private Paint.FontMetricsInt fontMetrics;
    public boolean fromEmojiKeyboard;
    public boolean full;
    public boolean invert;
    private boolean isAdded;
    private boolean isRemoved;
    float lastDrawnCx;
    float lastDrawnCy;
    protected int measuredSize;
    private int minimumLineHeight;
    private ValueAnimator moveAnimator;
    boolean positionChanged;
    private boolean preserveFontMetrics;
    private boolean recordPositions;
    private Runnable removedAction;
    private float scale;
    private ValueAnimator scaleAnimator;
    public float size;
    boolean spanDrawn;
    public boolean standard;
    public boolean top;

    public an(long j, float f, Paint.FontMetricsInt fontMetricsInt) {
        this.extraScale = 1.0f;
        this.full = false;
        this.top = false;
        this.invert = false;
        this.size = am.M(20.0f);
        this.cacheType = -1;
        this.recordPositions = true;
        this.documentId = j;
        this.scale = f;
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(fontMetricsInt.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = am.M(20.0f);
            }
        }
    }

    public static void applyFontMetricsForString(CharSequence charSequence, Paint paint) {
        if (charSequence instanceof Spannable) {
            an[] anVarArr = (an[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), an.class);
            if (anVarArr != null) {
                for (an anVar : anVarArr) {
                    anVar.applyFontMetrics(paint.getFontMetricsInt());
                }
            }
        }
    }

    public static an cloneSpan(an anVar, Paint.FontMetricsInt fontMetricsInt) {
        an anVar2;
        Paint.FontMetricsInt fontMetricsInt2;
        Paint.FontMetricsInt fontMetricsInt3;
        TLRPC.Document document = anVar.document;
        if (document != null) {
            float f = anVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt3 = fontMetricsInt;
            } else {
                fontMetricsInt3 = anVar.fontMetrics;
            }
            anVar2 = new an(document, f, fontMetricsInt3);
        } else {
            long j = anVar.documentId;
            float f2 = anVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt2 = fontMetricsInt;
            } else {
                fontMetricsInt2 = anVar.fontMetrics;
            }
            anVar2 = new an(j, f2, fontMetricsInt2);
        }
        if (fontMetricsInt != null) {
            anVar2.size = anVar.size;
        }
        anVar2.fromEmojiKeyboard = anVar.fromEmojiKeyboard;
        anVar2.isAdded = anVar.isAdded;
        anVar2.isRemoved = anVar.isRemoved;
        return anVar2;
    }

    public static CharSequence cloneSpans(CharSequence charSequence, int i, Paint.FontMetricsInt fontMetricsInt, float f) {
        an[] anVarArr;
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, spanned.length(), CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0 && ((anVarArr = (an[]) spanned.getSpans(0, spanned.length(), an.class)) == null || anVarArr.length > 0)) {
            charSequence = new SpannableString(spanned);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                CharacterStyle characterStyle = characterStyleArr[i2];
                if (characterStyle != null && (characterStyle instanceof an)) {
                    int spanStart = spanned.getSpanStart(characterStyle);
                    int spanEnd = spanned.getSpanEnd(characterStyleArr[i2]);
                    an anVar = (an) characterStyleArr[i2];
                    charSequence.removeSpan(anVar);
                    an cloneSpan = cloneSpan(anVar, fontMetricsInt);
                    if (i != -1) {
                        cloneSpan.cacheType = i;
                    }
                    cloneSpan.scale = anVar.scale * f;
                    charSequence.setSpan(cloneSpan, spanStart, spanEnd, 33);
                }
            }
        }
        return charSequence;
    }

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, wm wmVar, float f, List<qxa> list, float f2, float f3, float f4, float f5, ColorFilter colorFilter) {
        boolean z;
        float f6;
        float f7;
        ColorFilter colorFilter2;
        if (canvas != null && layout != null && wmVar != null) {
            ArrayList arrayList = wmVar.c;
            boolean z2 = false;
            if (ay3.m == 0.0f && f == 0.0f) {
                z = false;
            } else {
                canvas.save();
                canvas.translate(0.0f, ay3.m + am.M(20.0f * f));
                z = true;
            }
            long currentTimeMillis = System.currentTimeMillis();
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                ym ymVar = (ym) arrayList.get(i);
                if (ymVar.a == layout) {
                    ArrayList arrayList2 = ymVar.b;
                    int i2 = z2 ? 1 : 0;
                    ?? r8 = z2;
                    while (i2 < arrayList2.size()) {
                        vm vmVar = (vm) arrayList2.get(i2);
                        if (vmVar != null) {
                            pm pmVar = vmVar.f;
                            if (pmVar != null) {
                                pmVar.setColorFilter(colorFilter);
                            }
                            an anVar = vmVar.d;
                            if (anVar.spanDrawn) {
                                float f8 = anVar.measuredSize / 2.0f;
                                float f9 = anVar.lastDrawnCx;
                                float f10 = anVar.lastDrawnCy;
                                vmVar.e.set((int) (f9 - f8), (int) (f10 - f8), (int) (f9 + f8), (int) (f10 + f8));
                                if (list != null && !list.isEmpty() && vmVar.w) {
                                    f6 = 0.0f;
                                    f7 = Math.max(0.0f, list.get(r8).n);
                                } else {
                                    f6 = 0.0f;
                                    f7 = 1.0f;
                                }
                                vmVar.r = f4;
                                vmVar.s = f7;
                                if (f2 != f6 || f3 != f6) {
                                    Rect rect = vmVar.e;
                                    if (rect.bottom < f2 || rect.top > f3) {
                                        vmVar.n = true;
                                    }
                                }
                                vmVar.n = r8;
                                pm pmVar2 = vmVar.f;
                                int i3 = -1;
                                if (pmVar2 == null) {
                                    if (vmVar.h != null) {
                                        float extraScale = vmVar.d.getExtraScale();
                                        vmVar.h.setAlpha((int) (vmVar.s * 255.0f * f5));
                                        vmVar.h.setBounds(vmVar.e);
                                        if (extraScale == 1.0f && !vmVar.d.invert) {
                                            vmVar.h.draw(canvas);
                                        } else {
                                            canvas.save();
                                            if (!vmVar.d.invert) {
                                                i3 = 1;
                                            }
                                            canvas.scale(i3 * extraScale, extraScale, vmVar.e.centerX(), vmVar.e.centerY());
                                            vmVar.h.draw(canvas);
                                            canvas.restore();
                                        }
                                    }
                                } else if (pmVar2.k != null) {
                                    if (colorFilter == null) {
                                        colorFilter2 = jwb.v3;
                                    } else {
                                        colorFilter2 = colorFilter;
                                    }
                                    pmVar2.setColorFilter(colorFilter2);
                                    vmVar.f.p(currentTimeMillis);
                                    float extraScale2 = vmVar.d.getExtraScale();
                                    if (extraScale2 == 1.0f && !vmVar.d.invert) {
                                        pm pmVar3 = vmVar.f;
                                        Rect rect2 = vmVar.e;
                                        float f11 = vmVar.s * f5;
                                        gm gmVar = pmVar3.k;
                                        if (gmVar != null) {
                                            gmVar.j0(rect2);
                                            pmVar3.k.setAlpha(f11);
                                            pmVar3.k.h(canvas, null);
                                        }
                                    } else {
                                        canvas.save();
                                        if (!vmVar.d.invert) {
                                            i3 = 1;
                                        }
                                        canvas.scale(i3 * extraScale2, extraScale2, vmVar.e.centerX(), vmVar.e.centerY());
                                        pm pmVar4 = vmVar.f;
                                        Rect rect3 = vmVar.e;
                                        float f12 = vmVar.s * f5;
                                        gm gmVar2 = pmVar4.k;
                                        if (gmVar2 != null) {
                                            gmVar2.j0(rect3);
                                            pmVar4.k.setAlpha(f12);
                                            pmVar4.k.h(canvas, null);
                                        }
                                        canvas.restore();
                                    }
                                    if (vmVar.d.g()) {
                                        vmVar.invalidate();
                                    }
                                }
                            }
                        }
                        i2++;
                        r8 = 0;
                    }
                } else {
                    i++;
                    z2 = false;
                }
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public static boolean h(Layout layout, int i, int i2) {
        if (layout.getText() instanceof Spanned) {
            cvb[] cvbVarArr = (cvb[]) ((Spanned) layout.getText()).getSpans(Math.max(0, i), Math.min(layout.getText().length() - 1, i2), cvb.class);
            for (int i3 = 0; cvbVarArr != null && i3 < cvbVarArr.length; i3++) {
                cvb cvbVar = cvbVarArr[i3];
                if (cvbVar != null && cvbVar.b()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence onlyEmojiSpans(CharSequence charSequence) {
        CharacterStyle[] characterStyleArr;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (CharacterStyle characterStyle : (CharacterStyle[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), CharacterStyle.class)) {
            if (!(characterStyle instanceof an) && !(characterStyle instanceof xx3)) {
                spannableStringBuilder.removeSpan(characterStyle);
            }
        }
        return spannableStringBuilder;
    }

    public static void release(View view, LongSparseArray<pm> longSparseArray) {
        if (longSparseArray == null) {
            return;
        }
        for (int i = 0; i < longSparseArray.size(); i++) {
            pm valueAt = longSparseArray.valueAt(i);
            if (valueAt != null) {
                valueAt.o(view);
            }
        }
        longSparseArray.clear();
    }

    public static wm update(int i, View view, boolean z, wm wmVar, boolean z2, Layout... layoutArr) {
        int i2;
        an[] anVarArr;
        vm vmVar;
        int i3;
        int i4;
        wm wmVar2 = wmVar;
        Paint.FontMetricsInt fontMetricsInt = null;
        int i5 = 0;
        if (layoutArr != null && layoutArr.length > 0) {
            int i6 = 0;
            while (i6 < layoutArr.length) {
                Layout layout = layoutArr[i6];
                if (layout != null && (layout.getText() instanceof Spanned)) {
                    Spanned spanned = (Spanned) layout.getText();
                    anVarArr = (an[]) spanned.getSpans(i5, spanned.length(), an.class);
                    int i7 = i5;
                    ?? r0 = wmVar2;
                    while (anVarArr != null && i7 < anVarArr.length) {
                        an anVar = anVarArr[i7];
                        if (anVar == null) {
                            i3 = i6;
                        } else {
                            if (z2 && (layout.getText() instanceof Spannable)) {
                                int spanStart = spanned.getSpanStart(anVar);
                                int spanEnd = spanned.getSpanEnd(anVar);
                                Spannable spannable = (Spannable) spanned;
                                spannable.removeSpan(anVar);
                                anVar = cloneSpan(anVar, fontMetricsInt);
                                anVarArr[i7] = anVar;
                                spannable.setSpan(anVar, spanStart, spanEnd, 33);
                            }
                            if (r0 == 0) {
                                r0 = new Object();
                                r0.a = new ArrayList();
                                r0.b = new HashMap();
                                r0.c = new ArrayList();
                            }
                            ArrayList arrayList = r0.a;
                            int i8 = i5;
                            while (true) {
                                if (i8 < arrayList.size()) {
                                    if (((vm) arrayList.get(i8)).d == anVar && ((vm) arrayList.get(i8)).c == layout) {
                                        vmVar = (vm) arrayList.get(i8);
                                        break;
                                    }
                                    i8++;
                                } else {
                                    vmVar = fontMetricsInt;
                                    break;
                                }
                            }
                            if (vmVar == 0) {
                                vm vmVar2 = new vm(view, z);
                                vmVar2.c = layout;
                                if (anVar.standard) {
                                    i4 = 8;
                                } else {
                                    i4 = anVar.cacheType;
                                    if (i4 < 0) {
                                        i4 = i;
                                    }
                                }
                                if (anVar.documentAbsolutePath != null) {
                                    i3 = i6;
                                    vmVar2.f = pm.m(djc.t0, anVar.getDocumentId(), anVar.documentAbsolutePath, i4);
                                } else {
                                    i3 = i6;
                                    TLRPC.Document document = anVar.document;
                                    if (document != null) {
                                        vmVar2.f = pm.l(djc.t0, i4, document);
                                    } else {
                                        long j = anVar.documentId;
                                        if (j != 0) {
                                            vmVar2.f = pm.m(djc.t0, j, null, i4);
                                        }
                                    }
                                }
                                int i9 = anVar.cacheType;
                                if ((i9 == 20 || i9 == 21) && !TextUtils.isEmpty(anVar.emoji)) {
                                    pm pmVar = vmVar2.f;
                                    String str = anVar.emoji;
                                    if (pmVar != null) {
                                        pmVar.q(str);
                                    } else {
                                        vmVar2.h = ay3.g(str);
                                    }
                                }
                                vmVar2.w = h(layout, spanned.getSpanStart(anVar), spanned.getSpanEnd(anVar));
                                vmVar2.e = new Rect();
                                vmVar2.d = anVar;
                                arrayList.add(vmVar2);
                                HashMap hashMap = r0.b;
                                ym ymVar = (ym) hashMap.get(layout);
                                if (ymVar == null) {
                                    ymVar = new ym(vmVar2.a, layout);
                                    hashMap.put(layout, ymVar);
                                    r0.c.add(ymVar);
                                }
                                ymVar.b.add(vmVar2);
                                ymVar.a();
                                pm pmVar2 = vmVar2.f;
                                if (pmVar2 != null) {
                                    pmVar2.a(vmVar2);
                                }
                            } else {
                                i3 = i6;
                                vmVar.w = h(layout, spanned.getSpanStart(anVar), spanned.getSpanEnd(anVar));
                            }
                        }
                        i7++;
                        i6 = i3;
                        fontMetricsInt = null;
                        i5 = 0;
                        r0 = r0;
                    }
                    i2 = i6;
                    wmVar2 = r0;
                } else {
                    i2 = i6;
                    anVarArr = null;
                    wmVar2 = wmVar2;
                }
                if (wmVar2 != null) {
                    ArrayList arrayList2 = wmVar2.a;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        if (((vm) arrayList2.get(i10)).c == layout) {
                            an anVar2 = ((vm) arrayList2.get(i10)).d;
                            for (int i11 = 0; anVarArr != null && i11 < anVarArr.length; i11++) {
                                if (anVarArr[i11] != anVar2) {
                                }
                            }
                            wmVar2.b(i10);
                            i10--;
                        }
                        i10++;
                    }
                }
                i6 = i2 + 1;
                fontMetricsInt = null;
                i5 = 0;
            }
            if (wmVar2 != null) {
                ArrayList arrayList3 = wmVar2.a;
                int i12 = 0;
                while (i12 < arrayList3.size()) {
                    Layout layout2 = ((vm) arrayList3.get(i12)).c;
                    int i13 = 0;
                    while (true) {
                        if (i13 < layoutArr.length) {
                            if (layoutArr[i13] != layout2) {
                                i13++;
                            }
                        } else {
                            wmVar2.b(i12);
                            i12--;
                            break;
                        }
                    }
                    i12++;
                }
            }
            return wmVar2;
        } else if (wmVar2 != null) {
            ArrayList arrayList4 = wmVar2.a;
            arrayList4.clear();
            while (arrayList4.size() > 0) {
                wmVar2.b(0);
            }
            return null;
        } else {
            return null;
        }
    }

    public void applyFontMetrics(Paint.FontMetricsInt fontMetricsInt, int i) {
        this.fontMetrics = fontMetricsInt;
        this.cacheType = i;
    }

    @Override
    public void draw(android.graphics.Canvas r8, java.lang.CharSequence r9, int r10, int r11, float r12, int r13, int r14, int r15, android.graphics.Paint r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an.draw(android.graphics.Canvas, java.lang.CharSequence, int, int, float, int, int, int, android.graphics.Paint):void");
    }

    public final boolean g() {
        if (this.moveAnimator == null && this.scaleAnimator == null) {
            return false;
        }
        return true;
    }

    public long getDocumentId() {
        TLRPC.Document document = this.document;
        if (document != null) {
            return document.id;
        }
        return this.documentId;
    }

    public float getExtraScale() {
        if (this.isAdded) {
            lockPositionChanging = true;
            this.isAdded = false;
            this.extraScale = 0.0f;
            ValueAnimator valueAnimator = this.scaleAnimator;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.scaleAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.extraScale, 1.0f);
            this.scaleAnimator = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final an b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    an anVar = this.b;
                    switch (b) {
                        case 0:
                            anVar.i(valueAnimator2);
                            return;
                        default:
                            anVar.j(valueAnimator2);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new um(this, (byte) 0));
            this.scaleAnimator.setDuration(130L);
            this.scaleAnimator.setInterpolator(r63.f);
            this.scaleAnimator.start();
        } else if (this.isRemoved) {
            this.isRemoved = false;
            this.extraScale = 1.0f;
            ValueAnimator valueAnimator2 = this.scaleAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllListeners();
                this.scaleAnimator.cancel();
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.extraScale, 0.0f);
            this.scaleAnimator = ofFloat2;
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final an b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    an anVar = this.b;
                    switch (b) {
                        case 0:
                            anVar.i(valueAnimator22);
                            return;
                        default:
                            anVar.j(valueAnimator22);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new um(this, (byte) 1));
            this.scaleAnimator.setInterpolator(r63.f);
            this.scaleAnimator.setDuration(130L);
            this.scaleAnimator.start();
        }
        return this.extraScale;
    }

    @Override
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        Paint.FontMetricsInt fontMetricsInt2 = fontMetricsInt;
        if (this.preserveFontMetrics && fontMetricsInt2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i3 = fontMetricsInt2.top;
            i4 = fontMetricsInt2.ascent;
            i5 = fontMetricsInt2.descent;
            i6 = fontMetricsInt2.bottom;
            i7 = fontMetricsInt2.leading;
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (fontMetricsInt2 == null && this.top) {
            fontMetricsInt2 = paint.getFontMetricsInt();
        }
        if (fontMetricsInt2 == null) {
            i8 = 0;
            i9 = 0;
        } else {
            i8 = fontMetricsInt2.ascent;
            i9 = fontMetricsInt2.descent;
        }
        Paint.FontMetricsInt fontMetricsInt3 = this.fontMetrics;
        float f = this.size;
        if (fontMetricsInt3 == null) {
            int i10 = (int) f;
            int M = am.M(8.0f);
            int M2 = am.M(10.0f);
            if (fontMetricsInt2 != null) {
                float f2 = (-M2) - M;
                float f3 = this.scale;
                fontMetricsInt2.top = (int) (f2 * f3);
                float f4 = M2 - M;
                fontMetricsInt2.bottom = (int) (f4 * f3);
                fontMetricsInt2.ascent = (int) (f2 * f3);
                fontMetricsInt2.descent = (int) (f4 * f3);
                fontMetricsInt2.leading = 0;
            }
            this.measuredSize = (int) (i10 * this.scale);
        } else {
            this.measuredSize = (int) (f * this.scale);
            if (fontMetricsInt2 != null) {
                if (!this.full) {
                    fontMetricsInt2.ascent = fontMetricsInt3.ascent;
                    fontMetricsInt2.descent = fontMetricsInt3.descent;
                    fontMetricsInt2.top = fontMetricsInt3.top;
                    fontMetricsInt2.bottom = fontMetricsInt3.bottom;
                } else {
                    float abs = Math.abs(this.fontMetrics.top) + Math.abs(fontMetricsInt3.bottom);
                    fontMetricsInt2.ascent = (int) Math.ceil((this.fontMetrics.top / abs) * this.measuredSize);
                    fontMetricsInt2.descent = (int) Math.ceil((this.fontMetrics.bottom / abs) * this.measuredSize);
                    fontMetricsInt2.top = (int) Math.ceil((this.fontMetrics.top / abs) * this.measuredSize);
                    fontMetricsInt2.bottom = (int) Math.ceil((this.fontMetrics.bottom / abs) * this.measuredSize);
                }
            }
        }
        if (fontMetricsInt2 != null && this.top) {
            int i11 = fontMetricsInt2.ascent;
            int i12 = fontMetricsInt2.descent;
            int i13 = ((i9 - i12) + (i8 - i11)) / 2;
            fontMetricsInt2.ascent = i11 + i13;
            fontMetricsInt2.descent = i12 - i13;
        }
        if (z) {
            fontMetricsInt2.top = i3;
            fontMetricsInt2.ascent = i4;
            fontMetricsInt2.descent = i5;
            fontMetricsInt2.bottom = i6;
            fontMetricsInt2.leading = i7;
            int i14 = this.minimumLineHeight;
            int i15 = i5 - i4;
            if (i14 > i15) {
                int i16 = i14 - i15;
                int i17 = (i16 + 1) / 2;
                int i18 = i4 - i17;
                fontMetricsInt2.ascent = i18;
                fontMetricsInt2.descent = i5 + (i16 - i17);
                fontMetricsInt2.top = Math.min(i3, i18);
                fontMetricsInt2.bottom = Math.max(fontMetricsInt2.bottom, fontMetricsInt2.descent);
            }
        }
        return Math.max(0, this.measuredSize - 1);
    }

    public final void i(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.extraScale = floatValue;
        this.scale = am.U1(0.2f, 1.0f, floatValue);
        lockPositionChanging = false;
    }

    public final void j(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.extraScale = floatValue;
        this.scale = am.U1(0.0f, 1.0f, floatValue);
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(this.fontMetrics.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = am.M(20.0f);
            }
        }
    }

    public void setAdded() {
        this.isAdded = true;
        this.extraScale = 0.0f;
    }

    public void setAnimateChanges() {
        this.animateChanges = true;
    }

    public an setMinimumLineHeight(int i) {
        this.minimumLineHeight = i;
        return this;
    }

    public an setPreserveFontMetrics(boolean z) {
        this.preserveFontMetrics = z;
        return this;
    }

    public void setRemoved(Runnable runnable) {
        this.removedAction = runnable;
        this.isRemoved = true;
        this.extraScale = 1.0f;
    }

    public an setSize(int i) {
        this.size = i;
        return this;
    }

    public void applyFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
    }

    public static void release(View view, wm wmVar) {
        if (wmVar != null) {
            while (wmVar.a.size() > 0) {
                wmVar.b(0);
            }
        }
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt, int i, int i2) {
        this.fontMetrics = fontMetricsInt;
        this.size = i;
        this.cacheType = i2;
    }

    public an(TLRPC.Document document, float f, Paint.FontMetricsInt fontMetricsInt) {
        this(document.id, f, fontMetricsInt);
        this.document = document;
    }

    public an(long j, Paint.FontMetricsInt fontMetricsInt) {
        this(j, 1.2f, fontMetricsInt);
    }

    public an(TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        this(document.id, 1.2f, fontMetricsInt);
        this.document = document;
    }

    public static CharSequence cloneSpans(CharSequence charSequence, int i) {
        return cloneSpans(charSequence, i, null);
    }

    public static CharSequence cloneSpans(CharSequence charSequence, int i, Paint.FontMetricsInt fontMetricsInt) {
        return cloneSpans(charSequence, i, fontMetricsInt, 1.0f);
    }

    public static CharSequence cloneSpans(CharSequence charSequence) {
        return cloneSpans(charSequence, -1, null);
    }

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, wm wmVar, float f, List<qxa> list, float f2, float f3, float f4, float f5) {
        drawAnimatedEmojis(canvas, layout, wmVar, f, list, f2, f3, f4, f5, null);
    }

    public static wm update(int i, View view, wm wmVar, ArrayList<z97> arrayList, boolean z) {
        return update(i, view, false, wmVar, arrayList, z);
    }

    public static wm update(int i, View view, boolean z, wm wmVar, ArrayList<z97> arrayList) {
        return update(i, view, z, wmVar, arrayList, false);
    }

    public static wm update(int i, View view, boolean z, wm wmVar, ArrayList<z97> arrayList, boolean z2) {
        Layout[] layoutArr = new Layout[arrayList == null ? 0 : arrayList.size()];
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                layoutArr[i2] = arrayList.get(i2).e;
            }
        }
        return update(i, view, z, wmVar, z2, layoutArr);
    }

    public static wm update(int i, View view, wm wmVar, Layout... layoutArr) {
        return update(i, view, false, wmVar, layoutArr);
    }

    public static wm update(int i, View view, boolean z, wm wmVar, Layout... layoutArr) {
        return update(i, view, z, wmVar, false, layoutArr);
    }

    public static wm update(int i, View view, wm wmVar, ArrayList<z97> arrayList) {
        return update(i, view, wmVar, arrayList, false);
    }

    public static LongSparseArray<pm> update(View view, an[] anVarArr, LongSparseArray<pm> longSparseArray) {
        return update(0, view, anVarArr, longSparseArray);
    }

    public static LongSparseArray<pm> update(int i, View view, an[] anVarArr, LongSparseArray<pm> longSparseArray) {
        int i2;
        pm m;
        int i3;
        if (anVarArr == null) {
            return longSparseArray;
        }
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray<>();
        }
        int i4 = 0;
        while (i4 < longSparseArray.size()) {
            long keyAt = longSparseArray.keyAt(i4);
            pm pmVar = longSparseArray.get(keyAt);
            if (pmVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (an anVar : anVarArr) {
                    i3 = (anVar == null || anVar.getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                pmVar.o(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (an anVar2 : anVarArr) {
            if (anVar2 != null && longSparseArray.get(anVar2.getDocumentId()) == null) {
                if (anVar2.standard) {
                    i2 = 8;
                } else {
                    i2 = anVar2.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                TLRPC.Document document = anVar2.document;
                int i5 = djc.t0;
                if (document != null) {
                    m = pm.l(i5, i2, document);
                } else {
                    m = pm.m(i5, anVar2.documentId, null, i2);
                }
                m.b(view);
                longSparseArray.put(anVar2.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }

    public static LongSparseArray<pm> update(View view, ArrayList<an> arrayList, LongSparseArray<pm> longSparseArray) {
        return update(0, view, arrayList, longSparseArray);
    }

    public static LongSparseArray<pm> update(int i, View view, ArrayList<an> arrayList, LongSparseArray<pm> longSparseArray) {
        int i2;
        int i3;
        if (arrayList == null) {
            return longSparseArray;
        }
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray<>();
        }
        int i4 = 0;
        while (i4 < longSparseArray.size()) {
            long keyAt = longSparseArray.keyAt(i4);
            pm pmVar = longSparseArray.get(keyAt);
            if (pmVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (i3 = 0; i3 < arrayList.size(); i3 = i3 + 1) {
                    i3 = (arrayList.get(i3) == null || arrayList.get(i3).getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                pmVar.b(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            an anVar = arrayList.get(i5);
            if (anVar != null && longSparseArray.get(anVar.getDocumentId()) == null) {
                if (anVar.standard) {
                    i2 = 8;
                } else {
                    i2 = anVar.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                pm m = pm.m(djc.t0, anVar.documentId, null, i2);
                m.b(view);
                longSparseArray.put(anVar.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }
}
