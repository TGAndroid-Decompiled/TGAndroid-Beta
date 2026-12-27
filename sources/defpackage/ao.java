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
public class ao extends ReplacementSpan {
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

    public ao(long j, float f, Paint.FontMetricsInt fontMetricsInt) {
        this.extraScale = 1.0f;
        this.full = false;
        this.top = false;
        this.invert = false;
        this.size = an.M(20.0f);
        this.cacheType = -1;
        this.recordPositions = true;
        this.documentId = j;
        this.scale = f;
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(fontMetricsInt.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = an.M(20.0f);
            }
        }
    }

    public static void applyFontMetricsForString(CharSequence charSequence, Paint paint) {
        if (charSequence instanceof Spannable) {
            ao[] aoVarArr = (ao[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), ao.class);
            if (aoVarArr != null) {
                for (ao aoVar : aoVarArr) {
                    aoVar.applyFontMetrics(paint.getFontMetricsInt());
                }
            }
        }
    }

    public static ao cloneSpan(ao aoVar, Paint.FontMetricsInt fontMetricsInt) {
        ao aoVar2;
        Paint.FontMetricsInt fontMetricsInt2;
        Paint.FontMetricsInt fontMetricsInt3;
        TLRPC.Document document = aoVar.document;
        if (document != null) {
            float f = aoVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt3 = fontMetricsInt;
            } else {
                fontMetricsInt3 = aoVar.fontMetrics;
            }
            aoVar2 = new ao(document, f, fontMetricsInt3);
        } else {
            long j = aoVar.documentId;
            float f2 = aoVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt2 = fontMetricsInt;
            } else {
                fontMetricsInt2 = aoVar.fontMetrics;
            }
            aoVar2 = new ao(j, f2, fontMetricsInt2);
        }
        if (fontMetricsInt != null) {
            aoVar2.size = aoVar.size;
        }
        aoVar2.fromEmojiKeyboard = aoVar.fromEmojiKeyboard;
        aoVar2.isAdded = aoVar.isAdded;
        aoVar2.isRemoved = aoVar.isRemoved;
        return aoVar2;
    }

    public static CharSequence cloneSpans(CharSequence charSequence, int i, Paint.FontMetricsInt fontMetricsInt, float f) {
        ao[] aoVarArr;
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, spanned.length(), CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0 && ((aoVarArr = (ao[]) spanned.getSpans(0, spanned.length(), ao.class)) == null || aoVarArr.length > 0)) {
            charSequence = new SpannableString(spanned);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                CharacterStyle characterStyle = characterStyleArr[i2];
                if (characterStyle != null && (characterStyle instanceof ao)) {
                    int spanStart = spanned.getSpanStart(characterStyle);
                    int spanEnd = spanned.getSpanEnd(characterStyleArr[i2]);
                    ao aoVar = (ao) characterStyleArr[i2];
                    charSequence.removeSpan(aoVar);
                    ao cloneSpan = cloneSpan(aoVar, fontMetricsInt);
                    if (i != -1) {
                        cloneSpan.cacheType = i;
                    }
                    cloneSpan.scale = aoVar.scale * f;
                    charSequence.setSpan(cloneSpan, spanStart, spanEnd, 33);
                }
            }
        }
        return charSequence;
    }

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, wn wnVar, float f, List<r8b> list, float f2, float f3, float f4, float f5, ColorFilter colorFilter) {
        boolean z;
        float f6;
        float f7;
        ColorFilter colorFilter2;
        if (canvas != null && layout != null && wnVar != null) {
            ArrayList arrayList = wnVar.c;
            if (p24.m == 0.0f && f == 0.0f) {
                z = false;
            } else {
                canvas.save();
                canvas.translate(0.0f, p24.m + an.M(20.0f * f));
                z = true;
            }
            long currentTimeMillis = System.currentTimeMillis();
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                yn ynVar = (yn) arrayList.get(i);
                if (ynVar.a == layout) {
                    ArrayList arrayList2 = ynVar.b;
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        vn vnVar = (vn) arrayList2.get(i2);
                        if (vnVar != null) {
                            pn pnVar = vnVar.f;
                            if (pnVar != null) {
                                pnVar.setColorFilter(colorFilter);
                            }
                            ao aoVar = vnVar.d;
                            if (aoVar.spanDrawn) {
                                float f8 = aoVar.measuredSize / 2.0f;
                                float f9 = aoVar.lastDrawnCx;
                                float f10 = aoVar.lastDrawnCy;
                                vnVar.e.set((int) (f9 - f8), (int) (f10 - f8), (int) (f9 + f8), (int) (f10 + f8));
                                if (list != null && !list.isEmpty() && vnVar.w) {
                                    f6 = 0.0f;
                                    f7 = Math.max(0.0f, list.get(0).n);
                                } else {
                                    f6 = 0.0f;
                                    f7 = 1.0f;
                                }
                                vnVar.r = f4;
                                vnVar.s = f7;
                                if (f2 != f6 || f3 != f6) {
                                    Rect rect = vnVar.e;
                                    if (rect.bottom < f2 || rect.top > f3) {
                                        vnVar.n = true;
                                    }
                                }
                                vnVar.n = false;
                                pn pnVar2 = vnVar.f;
                                int i3 = -1;
                                if (pnVar2 == null) {
                                    if (vnVar.h != null) {
                                        float extraScale = vnVar.d.getExtraScale();
                                        vnVar.h.setAlpha((int) (vnVar.s * 255.0f * f5));
                                        vnVar.h.setBounds(vnVar.e);
                                        if (extraScale == 1.0f && !vnVar.d.invert) {
                                            vnVar.h.draw(canvas);
                                        } else {
                                            canvas.save();
                                            if (!vnVar.d.invert) {
                                                i3 = 1;
                                            }
                                            canvas.scale(i3 * extraScale, extraScale, vnVar.e.centerX(), vnVar.e.centerY());
                                            vnVar.h.draw(canvas);
                                            canvas.restore();
                                        }
                                    }
                                } else if (pnVar2.k != null) {
                                    if (colorFilter == null) {
                                        colorFilter2 = ord.p3;
                                    } else {
                                        colorFilter2 = colorFilter;
                                    }
                                    pnVar2.setColorFilter(colorFilter2);
                                    vnVar.f.p(currentTimeMillis);
                                    float extraScale2 = vnVar.d.getExtraScale();
                                    if (extraScale2 == 1.0f && !vnVar.d.invert) {
                                        pn pnVar3 = vnVar.f;
                                        Rect rect2 = vnVar.e;
                                        float f11 = vnVar.s * f5;
                                        gn gnVar = pnVar3.k;
                                        if (gnVar != null) {
                                            gnVar.i0(rect2);
                                            pnVar3.k.setAlpha(f11);
                                            pnVar3.k.g(canvas);
                                        }
                                    } else {
                                        canvas.save();
                                        if (!vnVar.d.invert) {
                                            i3 = 1;
                                        }
                                        canvas.scale(i3 * extraScale2, extraScale2, vnVar.e.centerX(), vnVar.e.centerY());
                                        pn pnVar4 = vnVar.f;
                                        Rect rect3 = vnVar.e;
                                        float f12 = vnVar.s * f5;
                                        gn gnVar2 = pnVar4.k;
                                        if (gnVar2 != null) {
                                            gnVar2.i0(rect3);
                                            pnVar4.k.setAlpha(f12);
                                            pnVar4.k.g(canvas);
                                        }
                                        canvas.restore();
                                    }
                                    ao aoVar2 = vnVar.d;
                                    if (aoVar2.moveAnimator != null || aoVar2.scaleAnimator != null) {
                                        vnVar.invalidate();
                                    }
                                }
                            }
                        }
                    }
                } else {
                    i++;
                }
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public static boolean g(Layout layout, int i, int i2) {
        if (layout.getText() instanceof Spanned) {
            hqd[] hqdVarArr = (hqd[]) ((Spanned) layout.getText()).getSpans(Math.max(0, i), Math.min(layout.getText().length() - 1, i2), hqd.class);
            for (int i3 = 0; hqdVarArr != null && i3 < hqdVarArr.length; i3++) {
                hqd hqdVar = hqdVarArr[i3];
                if (hqdVar != null && hqdVar.b()) {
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
            if (!(characterStyle instanceof ao) && !(characterStyle instanceof m24)) {
                spannableStringBuilder.removeSpan(characterStyle);
            }
        }
        return spannableStringBuilder;
    }

    public static void release(View view, LongSparseArray<pn> longSparseArray) {
        if (longSparseArray == null) {
            return;
        }
        for (int i = 0; i < longSparseArray.size(); i++) {
            pn valueAt = longSparseArray.valueAt(i);
            if (valueAt != null) {
                valueAt.o(view);
            }
        }
        longSparseArray.clear();
    }

    public static wn update(int i, View view, boolean z, wn wnVar, boolean z2, Layout... layoutArr) {
        int i2;
        ao[] aoVarArr;
        vn vnVar;
        int i3;
        int i4;
        wn wnVar2 = wnVar;
        Paint.FontMetricsInt fontMetricsInt = null;
        int i5 = 0;
        if (layoutArr != null && layoutArr.length > 0) {
            int i6 = 0;
            while (i6 < layoutArr.length) {
                Layout layout = layoutArr[i6];
                if (layout != null && (layout.getText() instanceof Spanned)) {
                    Spanned spanned = (Spanned) layout.getText();
                    aoVarArr = (ao[]) spanned.getSpans(i5, spanned.length(), ao.class);
                    int i7 = i5;
                    ?? r0 = wnVar2;
                    while (aoVarArr != null && i7 < aoVarArr.length) {
                        ao aoVar = aoVarArr[i7];
                        if (aoVar == null) {
                            i3 = i6;
                        } else {
                            if (z2 && (layout.getText() instanceof Spannable)) {
                                int spanStart = spanned.getSpanStart(aoVar);
                                int spanEnd = spanned.getSpanEnd(aoVar);
                                Spannable spannable = (Spannable) spanned;
                                spannable.removeSpan(aoVar);
                                aoVar = cloneSpan(aoVar, fontMetricsInt);
                                aoVarArr[i7] = aoVar;
                                spannable.setSpan(aoVar, spanStart, spanEnd, 33);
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
                                    if (((vn) arrayList.get(i8)).d == aoVar && ((vn) arrayList.get(i8)).c == layout) {
                                        vnVar = (vn) arrayList.get(i8);
                                        break;
                                    }
                                    i8++;
                                } else {
                                    vnVar = fontMetricsInt;
                                    break;
                                }
                            }
                            if (vnVar == 0) {
                                vn vnVar2 = new vn(view, z);
                                vnVar2.c = layout;
                                if (aoVar.standard) {
                                    i4 = 8;
                                } else {
                                    i4 = aoVar.cacheType;
                                    if (i4 < 0) {
                                        i4 = i;
                                    }
                                }
                                if (aoVar.documentAbsolutePath != null) {
                                    i3 = i6;
                                    vnVar2.f = pn.m(mfe.w0, aoVar.getDocumentId(), aoVar.documentAbsolutePath, i4);
                                } else {
                                    i3 = i6;
                                    TLRPC.Document document = aoVar.document;
                                    if (document != null) {
                                        vnVar2.f = pn.l(mfe.w0, i4, document);
                                    } else {
                                        long j = aoVar.documentId;
                                        if (j != 0) {
                                            vnVar2.f = pn.m(mfe.w0, j, null, i4);
                                        }
                                    }
                                }
                                int i9 = aoVar.cacheType;
                                if ((i9 == 20 || i9 == 21) && !TextUtils.isEmpty(aoVar.emoji)) {
                                    pn pnVar = vnVar2.f;
                                    String str = aoVar.emoji;
                                    if (pnVar != null) {
                                        pnVar.q(str);
                                    } else {
                                        vnVar2.h = p24.g(str);
                                    }
                                }
                                vnVar2.w = g(layout, spanned.getSpanStart(aoVar), spanned.getSpanEnd(aoVar));
                                vnVar2.e = new Rect();
                                vnVar2.d = aoVar;
                                arrayList.add(vnVar2);
                                HashMap hashMap = r0.b;
                                yn ynVar = (yn) hashMap.get(layout);
                                yn ynVar2 = ynVar;
                                if (ynVar == null) {
                                    ?? obj = new Object();
                                    obj.b = new ArrayList();
                                    obj.a = layout;
                                    hashMap.put(layout, obj);
                                    r0.c.add(obj);
                                    ynVar2 = obj;
                                }
                                ynVar2.b.add(vnVar2);
                                pn pnVar2 = vnVar2.f;
                                if (pnVar2 != null) {
                                    pnVar2.a(vnVar2);
                                }
                            } else {
                                i3 = i6;
                                vnVar.w = g(layout, spanned.getSpanStart(aoVar), spanned.getSpanEnd(aoVar));
                            }
                        }
                        i7++;
                        i6 = i3;
                        fontMetricsInt = null;
                        i5 = 0;
                        r0 = r0;
                    }
                    i2 = i6;
                    wnVar2 = r0;
                } else {
                    i2 = i6;
                    aoVarArr = null;
                    wnVar2 = wnVar2;
                }
                if (wnVar2 != null) {
                    ArrayList arrayList2 = wnVar2.a;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        if (((vn) arrayList2.get(i10)).c == layout) {
                            ao aoVar2 = ((vn) arrayList2.get(i10)).d;
                            for (int i11 = 0; aoVarArr != null && i11 < aoVarArr.length; i11++) {
                                if (aoVarArr[i11] != aoVar2) {
                                }
                            }
                            wnVar2.b(i10);
                            i10--;
                        }
                        i10++;
                    }
                }
                i6 = i2 + 1;
                fontMetricsInt = null;
                i5 = 0;
            }
            if (wnVar2 != null) {
                ArrayList arrayList3 = wnVar2.a;
                int i12 = 0;
                while (i12 < arrayList3.size()) {
                    Layout layout2 = ((vn) arrayList3.get(i12)).c;
                    int i13 = 0;
                    while (true) {
                        if (i13 < layoutArr.length) {
                            if (layoutArr[i13] != layout2) {
                                i13++;
                            }
                        } else {
                            wnVar2.b(i12);
                            i12--;
                            break;
                        }
                    }
                    i12++;
                }
            }
            return wnVar2;
        } else if (wnVar2 != null) {
            ArrayList arrayList4 = wnVar2.a;
            arrayList4.clear();
            while (arrayList4.size() > 0) {
                wnVar2.b(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ao.draw(android.graphics.Canvas, java.lang.CharSequence, int, int, float, int, int, int, android.graphics.Paint):void");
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
                public final ao b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    ao aoVar = this.b;
                    switch (b) {
                        case 0:
                            aoVar.h(valueAnimator2);
                            return;
                        default:
                            aoVar.i(valueAnimator2);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new un(this, (byte) 0));
            this.scaleAnimator.setDuration(130L);
            this.scaleAnimator.setInterpolator(d93.f);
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
                public final ao b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    ao aoVar = this.b;
                    switch (b) {
                        case 0:
                            aoVar.h(valueAnimator22);
                            return;
                        default:
                            aoVar.i(valueAnimator22);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new un(this, (byte) 1));
            this.scaleAnimator.setInterpolator(d93.f);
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
            int M = an.M(8.0f);
            int M2 = an.M(10.0f);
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

    public final void h(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.extraScale = floatValue;
        this.scale = an.V1(0.2f, 1.0f, floatValue);
        lockPositionChanging = false;
    }

    public final void i(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.extraScale = floatValue;
        this.scale = an.V1(0.0f, 1.0f, floatValue);
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(this.fontMetrics.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = an.M(20.0f);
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

    public ao setMinimumLineHeight(int i) {
        this.minimumLineHeight = i;
        return this;
    }

    public ao setPreserveFontMetrics(boolean z) {
        this.preserveFontMetrics = z;
        return this;
    }

    public void setRemoved(Runnable runnable) {
        this.removedAction = runnable;
        this.isRemoved = true;
        this.extraScale = 1.0f;
    }

    public ao setSize(int i) {
        this.size = i;
        return this;
    }

    public void applyFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
    }

    public static void release(View view, wn wnVar) {
        if (wnVar != null) {
            while (wnVar.a.size() > 0) {
                wnVar.b(0);
            }
        }
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt, int i, int i2) {
        this.fontMetrics = fontMetricsInt;
        this.size = i;
        this.cacheType = i2;
    }

    public ao(TLRPC.Document document, float f, Paint.FontMetricsInt fontMetricsInt) {
        this(document.id, f, fontMetricsInt);
        this.document = document;
    }

    public ao(long j, Paint.FontMetricsInt fontMetricsInt) {
        this(j, 1.2f, fontMetricsInt);
    }

    public ao(TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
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

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, wn wnVar, float f, List<r8b> list, float f2, float f3, float f4, float f5) {
        drawAnimatedEmojis(canvas, layout, wnVar, f, list, f2, f3, f4, f5, null);
    }

    public static wn update(int i, View view, wn wnVar, ArrayList<sh7> arrayList, boolean z) {
        return update(i, view, false, wnVar, arrayList, z);
    }

    public static wn update(int i, View view, boolean z, wn wnVar, ArrayList<sh7> arrayList) {
        return update(i, view, z, wnVar, arrayList, false);
    }

    public static wn update(int i, View view, boolean z, wn wnVar, ArrayList<sh7> arrayList, boolean z2) {
        Layout[] layoutArr = new Layout[arrayList == null ? 0 : arrayList.size()];
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                layoutArr[i2] = arrayList.get(i2).e;
            }
        }
        return update(i, view, z, wnVar, z2, layoutArr);
    }

    public static wn update(int i, View view, wn wnVar, Layout... layoutArr) {
        return update(i, view, false, wnVar, layoutArr);
    }

    public static wn update(int i, View view, boolean z, wn wnVar, Layout... layoutArr) {
        return update(i, view, z, wnVar, false, layoutArr);
    }

    public static wn update(int i, View view, wn wnVar, ArrayList<sh7> arrayList) {
        return update(i, view, wnVar, arrayList, false);
    }

    public static LongSparseArray<pn> update(View view, ao[] aoVarArr, LongSparseArray<pn> longSparseArray) {
        return update(0, view, aoVarArr, longSparseArray);
    }

    public static LongSparseArray<pn> update(int i, View view, ao[] aoVarArr, LongSparseArray<pn> longSparseArray) {
        int i2;
        pn m;
        int i3;
        if (aoVarArr == null) {
            return longSparseArray;
        }
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray<>();
        }
        int i4 = 0;
        while (i4 < longSparseArray.size()) {
            long keyAt = longSparseArray.keyAt(i4);
            pn pnVar = longSparseArray.get(keyAt);
            if (pnVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (ao aoVar : aoVarArr) {
                    i3 = (aoVar == null || aoVar.getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                pnVar.o(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (ao aoVar2 : aoVarArr) {
            if (aoVar2 != null && longSparseArray.get(aoVar2.getDocumentId()) == null) {
                if (aoVar2.standard) {
                    i2 = 8;
                } else {
                    i2 = aoVar2.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                TLRPC.Document document = aoVar2.document;
                int i5 = mfe.w0;
                if (document != null) {
                    m = pn.l(i5, i2, document);
                } else {
                    m = pn.m(i5, aoVar2.documentId, null, i2);
                }
                m.b(view);
                longSparseArray.put(aoVar2.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }

    public static LongSparseArray<pn> update(View view, ArrayList<ao> arrayList, LongSparseArray<pn> longSparseArray) {
        return update(0, view, arrayList, longSparseArray);
    }

    public static LongSparseArray<pn> update(int i, View view, ArrayList<ao> arrayList, LongSparseArray<pn> longSparseArray) {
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
            pn pnVar = longSparseArray.get(keyAt);
            if (pnVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (i3 = 0; i3 < arrayList.size(); i3 = i3 + 1) {
                    i3 = (arrayList.get(i3) == null || arrayList.get(i3).getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                pnVar.b(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            ao aoVar = arrayList.get(i5);
            if (aoVar != null && longSparseArray.get(aoVar.getDocumentId()) == null) {
                if (aoVar.standard) {
                    i2 = 8;
                } else {
                    i2 = aoVar.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                pn m = pn.m(mfe.w0, aoVar.documentId, null, i2);
                m.b(view);
                longSparseArray.put(aoVar.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }
}
