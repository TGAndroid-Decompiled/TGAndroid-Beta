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
public class hn extends ReplacementSpan {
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

    public hn(long j, float f, Paint.FontMetricsInt fontMetricsInt) {
        this.extraScale = 1.0f;
        this.full = false;
        this.top = false;
        this.invert = false;
        this.size = hm.L(20.0f);
        this.cacheType = -1;
        this.recordPositions = true;
        this.documentId = j;
        this.scale = f;
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(fontMetricsInt.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = hm.L(20.0f);
            }
        }
    }

    public static void applyFontMetricsForString(CharSequence charSequence, Paint paint) {
        if (charSequence instanceof Spannable) {
            hn[] hnVarArr = (hn[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), hn.class);
            if (hnVarArr != null) {
                for (hn hnVar : hnVarArr) {
                    hnVar.applyFontMetrics(paint.getFontMetricsInt());
                }
            }
        }
    }

    public static hn cloneSpan(hn hnVar, Paint.FontMetricsInt fontMetricsInt) {
        hn hnVar2;
        Paint.FontMetricsInt fontMetricsInt2;
        Paint.FontMetricsInt fontMetricsInt3;
        TLRPC.Document document = hnVar.document;
        if (document != null) {
            float f = hnVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt3 = fontMetricsInt;
            } else {
                fontMetricsInt3 = hnVar.fontMetrics;
            }
            hnVar2 = new hn(document, f, fontMetricsInt3);
        } else {
            long j = hnVar.documentId;
            float f2 = hnVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt2 = fontMetricsInt;
            } else {
                fontMetricsInt2 = hnVar.fontMetrics;
            }
            hnVar2 = new hn(j, f2, fontMetricsInt2);
        }
        if (fontMetricsInt != null) {
            hnVar2.size = hnVar.size;
        }
        hnVar2.fromEmojiKeyboard = hnVar.fromEmojiKeyboard;
        hnVar2.isAdded = hnVar.isAdded;
        hnVar2.isRemoved = hnVar.isRemoved;
        return hnVar2;
    }

    public static CharSequence cloneSpans(CharSequence charSequence, int i, Paint.FontMetricsInt fontMetricsInt, float f) {
        hn[] hnVarArr;
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, spanned.length(), CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0 && ((hnVarArr = (hn[]) spanned.getSpans(0, spanned.length(), hn.class)) == null || hnVarArr.length > 0)) {
            charSequence = new SpannableString(spanned);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                CharacterStyle characterStyle = characterStyleArr[i2];
                if (characterStyle != null && (characterStyle instanceof hn)) {
                    int spanStart = spanned.getSpanStart(characterStyle);
                    int spanEnd = spanned.getSpanEnd(characterStyleArr[i2]);
                    hn hnVar = (hn) characterStyleArr[i2];
                    charSequence.removeSpan(hnVar);
                    hn cloneSpan = cloneSpan(hnVar, fontMetricsInt);
                    if (i != -1) {
                        cloneSpan.cacheType = i;
                    }
                    cloneSpan.scale = hnVar.scale * f;
                    charSequence.setSpan(cloneSpan, spanStart, spanEnd, 33);
                }
            }
        }
        return charSequence;
    }

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, dn dnVar, float f, List<isa> list, float f2, float f3, float f4, float f5, ColorFilter colorFilter) {
        boolean z;
        float f6;
        float f7;
        ColorFilter colorFilter2;
        if (canvas != null && layout != null && dnVar != null) {
            ArrayList arrayList = dnVar.c;
            boolean z2 = false;
            if (uw3.m == 0.0f && f == 0.0f) {
                z = false;
            } else {
                canvas.save();
                canvas.translate(0.0f, uw3.m + hm.L(20.0f * f));
                z = true;
            }
            long currentTimeMillis = System.currentTimeMillis();
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                fn fnVar = (fn) arrayList.get(i);
                if (fnVar.a == layout) {
                    ArrayList arrayList2 = fnVar.b;
                    int i2 = z2 ? 1 : 0;
                    ?? r8 = z2;
                    while (i2 < arrayList2.size()) {
                        cn cnVar = (cn) arrayList2.get(i2);
                        if (cnVar != null) {
                            wm wmVar = cnVar.f;
                            if (wmVar != null) {
                                wmVar.setColorFilter(colorFilter);
                            }
                            hn hnVar = cnVar.d;
                            if (hnVar.spanDrawn) {
                                float f8 = hnVar.measuredSize / 2.0f;
                                float f9 = hnVar.lastDrawnCx;
                                float f10 = hnVar.lastDrawnCy;
                                cnVar.e.set((int) (f9 - f8), (int) (f10 - f8), (int) (f9 + f8), (int) (f10 + f8));
                                if (list != null && !list.isEmpty() && cnVar.w) {
                                    f6 = 0.0f;
                                    f7 = Math.max(0.0f, list.get(r8).n);
                                } else {
                                    f6 = 0.0f;
                                    f7 = 1.0f;
                                }
                                cnVar.r = f4;
                                cnVar.s = f7;
                                if (f2 != f6 || f3 != f6) {
                                    Rect rect = cnVar.e;
                                    if (rect.bottom < f2 || rect.top > f3) {
                                        cnVar.n = true;
                                    }
                                }
                                cnVar.n = r8;
                                wm wmVar2 = cnVar.f;
                                int i3 = -1;
                                if (wmVar2 == null) {
                                    if (cnVar.h != null) {
                                        float extraScale = cnVar.d.getExtraScale();
                                        cnVar.h.setAlpha((int) (cnVar.s * 255.0f * f5));
                                        cnVar.h.setBounds(cnVar.e);
                                        if (extraScale == 1.0f && !cnVar.d.invert) {
                                            cnVar.h.draw(canvas);
                                        } else {
                                            canvas.save();
                                            if (!cnVar.d.invert) {
                                                i3 = 1;
                                            }
                                            canvas.scale(i3 * extraScale, extraScale, cnVar.e.centerX(), cnVar.e.centerY());
                                            cnVar.h.draw(canvas);
                                            canvas.restore();
                                        }
                                    }
                                } else if (wmVar2.k != null) {
                                    if (colorFilter == null) {
                                        colorFilter2 = brb.v3;
                                    } else {
                                        colorFilter2 = colorFilter;
                                    }
                                    wmVar2.setColorFilter(colorFilter2);
                                    cnVar.f.p(currentTimeMillis);
                                    float extraScale2 = cnVar.d.getExtraScale();
                                    if (extraScale2 == 1.0f && !cnVar.d.invert) {
                                        wm wmVar3 = cnVar.f;
                                        Rect rect2 = cnVar.e;
                                        float f11 = cnVar.s * f5;
                                        nm nmVar = wmVar3.k;
                                        if (nmVar != null) {
                                            nmVar.j0(rect2);
                                            wmVar3.k.setAlpha(f11);
                                            wmVar3.k.h(canvas, null);
                                        }
                                    } else {
                                        canvas.save();
                                        if (!cnVar.d.invert) {
                                            i3 = 1;
                                        }
                                        canvas.scale(i3 * extraScale2, extraScale2, cnVar.e.centerX(), cnVar.e.centerY());
                                        wm wmVar4 = cnVar.f;
                                        Rect rect3 = cnVar.e;
                                        float f12 = cnVar.s * f5;
                                        nm nmVar2 = wmVar4.k;
                                        if (nmVar2 != null) {
                                            nmVar2.j0(rect3);
                                            wmVar4.k.setAlpha(f12);
                                            wmVar4.k.h(canvas, null);
                                        }
                                        canvas.restore();
                                    }
                                    if (cnVar.d.g()) {
                                        cnVar.invalidate();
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
            tpb[] tpbVarArr = (tpb[]) ((Spanned) layout.getText()).getSpans(Math.max(0, i), Math.min(layout.getText().length() - 1, i2), tpb.class);
            for (int i3 = 0; tpbVarArr != null && i3 < tpbVarArr.length; i3++) {
                tpb tpbVar = tpbVarArr[i3];
                if (tpbVar != null && tpbVar.b()) {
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
            if (!(characterStyle instanceof hn) && !(characterStyle instanceof rw3)) {
                spannableStringBuilder.removeSpan(characterStyle);
            }
        }
        return spannableStringBuilder;
    }

    public static void release(View view, LongSparseArray<wm> longSparseArray) {
        if (longSparseArray == null) {
            return;
        }
        for (int i = 0; i < longSparseArray.size(); i++) {
            wm valueAt = longSparseArray.valueAt(i);
            if (valueAt != null) {
                valueAt.o(view);
            }
        }
        longSparseArray.clear();
    }

    public static dn update(int i, View view, boolean z, dn dnVar, boolean z2, Layout... layoutArr) {
        int i2;
        hn[] hnVarArr;
        cn cnVar;
        int i3;
        int i4;
        dn dnVar2 = dnVar;
        Paint.FontMetricsInt fontMetricsInt = null;
        int i5 = 0;
        if (layoutArr != null && layoutArr.length > 0) {
            int i6 = 0;
            while (i6 < layoutArr.length) {
                Layout layout = layoutArr[i6];
                if (layout != null && (layout.getText() instanceof Spanned)) {
                    Spanned spanned = (Spanned) layout.getText();
                    hnVarArr = (hn[]) spanned.getSpans(i5, spanned.length(), hn.class);
                    int i7 = i5;
                    ?? r0 = dnVar2;
                    while (hnVarArr != null && i7 < hnVarArr.length) {
                        hn hnVar = hnVarArr[i7];
                        if (hnVar == null) {
                            i3 = i6;
                        } else {
                            if (z2 && (layout.getText() instanceof Spannable)) {
                                int spanStart = spanned.getSpanStart(hnVar);
                                int spanEnd = spanned.getSpanEnd(hnVar);
                                Spannable spannable = (Spannable) spanned;
                                spannable.removeSpan(hnVar);
                                hnVar = cloneSpan(hnVar, fontMetricsInt);
                                hnVarArr[i7] = hnVar;
                                spannable.setSpan(hnVar, spanStart, spanEnd, 33);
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
                                    if (((cn) arrayList.get(i8)).d == hnVar && ((cn) arrayList.get(i8)).c == layout) {
                                        cnVar = (cn) arrayList.get(i8);
                                        break;
                                    }
                                    i8++;
                                } else {
                                    cnVar = fontMetricsInt;
                                    break;
                                }
                            }
                            if (cnVar == 0) {
                                cn cnVar2 = new cn(view, z);
                                cnVar2.c = layout;
                                if (hnVar.standard) {
                                    i4 = 8;
                                } else {
                                    i4 = hnVar.cacheType;
                                    if (i4 < 0) {
                                        i4 = i;
                                    }
                                }
                                if (hnVar.documentAbsolutePath != null) {
                                    i3 = i6;
                                    cnVar2.f = wm.m(aec.t0, hnVar.getDocumentId(), hnVar.documentAbsolutePath, i4);
                                } else {
                                    i3 = i6;
                                    TLRPC.Document document = hnVar.document;
                                    if (document != null) {
                                        cnVar2.f = wm.l(aec.t0, i4, document);
                                    } else {
                                        long j = hnVar.documentId;
                                        if (j != 0) {
                                            cnVar2.f = wm.m(aec.t0, j, null, i4);
                                        }
                                    }
                                }
                                int i9 = hnVar.cacheType;
                                if ((i9 == 20 || i9 == 21) && !TextUtils.isEmpty(hnVar.emoji)) {
                                    wm wmVar = cnVar2.f;
                                    String str = hnVar.emoji;
                                    if (wmVar != null) {
                                        wmVar.q(str);
                                    } else {
                                        cnVar2.h = uw3.g(str);
                                    }
                                }
                                cnVar2.w = h(layout, spanned.getSpanStart(hnVar), spanned.getSpanEnd(hnVar));
                                cnVar2.e = new Rect();
                                cnVar2.d = hnVar;
                                arrayList.add(cnVar2);
                                HashMap hashMap = r0.b;
                                fn fnVar = (fn) hashMap.get(layout);
                                if (fnVar == null) {
                                    fnVar = new fn(cnVar2.a, layout);
                                    hashMap.put(layout, fnVar);
                                    r0.c.add(fnVar);
                                }
                                fnVar.b.add(cnVar2);
                                fnVar.a();
                                wm wmVar2 = cnVar2.f;
                                if (wmVar2 != null) {
                                    wmVar2.a(cnVar2);
                                }
                            } else {
                                i3 = i6;
                                cnVar.w = h(layout, spanned.getSpanStart(hnVar), spanned.getSpanEnd(hnVar));
                            }
                        }
                        i7++;
                        i6 = i3;
                        fontMetricsInt = null;
                        i5 = 0;
                        r0 = r0;
                    }
                    i2 = i6;
                    dnVar2 = r0;
                } else {
                    i2 = i6;
                    hnVarArr = null;
                    dnVar2 = dnVar2;
                }
                if (dnVar2 != null) {
                    ArrayList arrayList2 = dnVar2.a;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        if (((cn) arrayList2.get(i10)).c == layout) {
                            hn hnVar2 = ((cn) arrayList2.get(i10)).d;
                            for (int i11 = 0; hnVarArr != null && i11 < hnVarArr.length; i11++) {
                                if (hnVarArr[i11] != hnVar2) {
                                }
                            }
                            dnVar2.b(i10);
                            i10--;
                        }
                        i10++;
                    }
                }
                i6 = i2 + 1;
                fontMetricsInt = null;
                i5 = 0;
            }
            if (dnVar2 != null) {
                ArrayList arrayList3 = dnVar2.a;
                int i12 = 0;
                while (i12 < arrayList3.size()) {
                    Layout layout2 = ((cn) arrayList3.get(i12)).c;
                    int i13 = 0;
                    while (true) {
                        if (i13 < layoutArr.length) {
                            if (layoutArr[i13] != layout2) {
                                i13++;
                            }
                        } else {
                            dnVar2.b(i12);
                            i12--;
                            break;
                        }
                    }
                    i12++;
                }
            }
            return dnVar2;
        } else if (dnVar2 != null) {
            ArrayList arrayList4 = dnVar2.a;
            arrayList4.clear();
            while (arrayList4.size() > 0) {
                dnVar2.b(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hn.draw(android.graphics.Canvas, java.lang.CharSequence, int, int, float, int, int, int, android.graphics.Paint):void");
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
                public final hn b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    hn hnVar = this.b;
                    switch (b) {
                        case 0:
                            hnVar.i(valueAnimator2);
                            return;
                        default:
                            hnVar.j(valueAnimator2);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new bn(this, (byte) 0));
            this.scaleAnimator.setDuration(130L);
            this.scaleAnimator.setInterpolator(r53.f);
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
                public final hn b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    hn hnVar = this.b;
                    switch (b) {
                        case 0:
                            hnVar.i(valueAnimator22);
                            return;
                        default:
                            hnVar.j(valueAnimator22);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new bn(this, (byte) 1));
            this.scaleAnimator.setInterpolator(r53.f);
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
            int L = hm.L(8.0f);
            int L2 = hm.L(10.0f);
            if (fontMetricsInt2 != null) {
                float f2 = (-L2) - L;
                float f3 = this.scale;
                fontMetricsInt2.top = (int) (f2 * f3);
                float f4 = L2 - L;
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
        this.scale = hm.R1(0.2f, 1.0f, floatValue);
        lockPositionChanging = false;
    }

    public final void j(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.extraScale = floatValue;
        this.scale = hm.R1(0.0f, 1.0f, floatValue);
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(this.fontMetrics.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = hm.L(20.0f);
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

    public hn setMinimumLineHeight(int i) {
        this.minimumLineHeight = i;
        return this;
    }

    public hn setPreserveFontMetrics(boolean z) {
        this.preserveFontMetrics = z;
        return this;
    }

    public void setRemoved(Runnable runnable) {
        this.removedAction = runnable;
        this.isRemoved = true;
        this.extraScale = 1.0f;
    }

    public hn setSize(int i) {
        this.size = i;
        return this;
    }

    public void applyFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
    }

    public static void release(View view, dn dnVar) {
        if (dnVar != null) {
            while (dnVar.a.size() > 0) {
                dnVar.b(0);
            }
        }
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt, int i, int i2) {
        this.fontMetrics = fontMetricsInt;
        this.size = i;
        this.cacheType = i2;
    }

    public hn(TLRPC.Document document, float f, Paint.FontMetricsInt fontMetricsInt) {
        this(document.id, f, fontMetricsInt);
        this.document = document;
    }

    public hn(long j, Paint.FontMetricsInt fontMetricsInt) {
        this(j, 1.2f, fontMetricsInt);
    }

    public hn(TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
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

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, dn dnVar, float f, List<isa> list, float f2, float f3, float f4, float f5) {
        drawAnimatedEmojis(canvas, layout, dnVar, f, list, f2, f3, f4, f5, null);
    }

    public static dn update(int i, View view, dn dnVar, ArrayList<p67> arrayList, boolean z) {
        return update(i, view, false, dnVar, arrayList, z);
    }

    public static dn update(int i, View view, boolean z, dn dnVar, ArrayList<p67> arrayList) {
        return update(i, view, z, dnVar, arrayList, false);
    }

    public static dn update(int i, View view, boolean z, dn dnVar, ArrayList<p67> arrayList, boolean z2) {
        Layout[] layoutArr = new Layout[arrayList == null ? 0 : arrayList.size()];
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                layoutArr[i2] = arrayList.get(i2).e;
            }
        }
        return update(i, view, z, dnVar, z2, layoutArr);
    }

    public static dn update(int i, View view, dn dnVar, Layout... layoutArr) {
        return update(i, view, false, dnVar, layoutArr);
    }

    public static dn update(int i, View view, boolean z, dn dnVar, Layout... layoutArr) {
        return update(i, view, z, dnVar, false, layoutArr);
    }

    public static dn update(int i, View view, dn dnVar, ArrayList<p67> arrayList) {
        return update(i, view, dnVar, arrayList, false);
    }

    public static LongSparseArray<wm> update(View view, hn[] hnVarArr, LongSparseArray<wm> longSparseArray) {
        return update(0, view, hnVarArr, longSparseArray);
    }

    public static LongSparseArray<wm> update(int i, View view, hn[] hnVarArr, LongSparseArray<wm> longSparseArray) {
        int i2;
        wm m;
        int i3;
        if (hnVarArr == null) {
            return longSparseArray;
        }
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray<>();
        }
        int i4 = 0;
        while (i4 < longSparseArray.size()) {
            long keyAt = longSparseArray.keyAt(i4);
            wm wmVar = longSparseArray.get(keyAt);
            if (wmVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (hn hnVar : hnVarArr) {
                    i3 = (hnVar == null || hnVar.getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                wmVar.o(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (hn hnVar2 : hnVarArr) {
            if (hnVar2 != null && longSparseArray.get(hnVar2.getDocumentId()) == null) {
                if (hnVar2.standard) {
                    i2 = 8;
                } else {
                    i2 = hnVar2.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                TLRPC.Document document = hnVar2.document;
                int i5 = aec.t0;
                if (document != null) {
                    m = wm.l(i5, i2, document);
                } else {
                    m = wm.m(i5, hnVar2.documentId, null, i2);
                }
                m.b(view);
                longSparseArray.put(hnVar2.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }

    public static LongSparseArray<wm> update(View view, ArrayList<hn> arrayList, LongSparseArray<wm> longSparseArray) {
        return update(0, view, arrayList, longSparseArray);
    }

    public static LongSparseArray<wm> update(int i, View view, ArrayList<hn> arrayList, LongSparseArray<wm> longSparseArray) {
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
            wm wmVar = longSparseArray.get(keyAt);
            if (wmVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (i3 = 0; i3 < arrayList.size(); i3 = i3 + 1) {
                    i3 = (arrayList.get(i3) == null || arrayList.get(i3).getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                wmVar.b(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            hn hnVar = arrayList.get(i5);
            if (hnVar != null && longSparseArray.get(hnVar.getDocumentId()) == null) {
                if (hnVar.standard) {
                    i2 = 8;
                } else {
                    i2 = hnVar.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                wm m = wm.m(aec.t0, hnVar.documentId, null, i2);
                m.b(view);
                longSparseArray.put(hnVar.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }
}
