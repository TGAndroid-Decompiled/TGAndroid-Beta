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
public class pn extends ReplacementSpan {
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

    public pn(long j, float f, Paint.FontMetricsInt fontMetricsInt) {
        this.extraScale = 1.0f;
        this.full = false;
        this.top = false;
        this.invert = false;
        this.size = pm.M(20.0f);
        this.cacheType = -1;
        this.recordPositions = true;
        this.documentId = j;
        this.scale = f;
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(fontMetricsInt.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = pm.M(20.0f);
            }
        }
    }

    public static void applyFontMetricsForString(CharSequence charSequence, Paint paint) {
        if (charSequence instanceof Spannable) {
            pn[] pnVarArr = (pn[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), pn.class);
            if (pnVarArr != null) {
                for (pn pnVar : pnVarArr) {
                    pnVar.applyFontMetrics(paint.getFontMetricsInt());
                }
            }
        }
    }

    public static pn cloneSpan(pn pnVar, Paint.FontMetricsInt fontMetricsInt) {
        pn pnVar2;
        Paint.FontMetricsInt fontMetricsInt2;
        Paint.FontMetricsInt fontMetricsInt3;
        TLRPC.Document document = pnVar.document;
        if (document != null) {
            float f = pnVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt3 = fontMetricsInt;
            } else {
                fontMetricsInt3 = pnVar.fontMetrics;
            }
            pnVar2 = new pn(document, f, fontMetricsInt3);
        } else {
            long j = pnVar.documentId;
            float f2 = pnVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt2 = fontMetricsInt;
            } else {
                fontMetricsInt2 = pnVar.fontMetrics;
            }
            pnVar2 = new pn(j, f2, fontMetricsInt2);
        }
        if (fontMetricsInt != null) {
            pnVar2.size = pnVar.size;
        }
        pnVar2.standard = pnVar.standard;
        pnVar2.invert = pnVar.invert;
        pnVar2.fromEmojiKeyboard = pnVar.fromEmojiKeyboard;
        pnVar2.isAdded = pnVar.isAdded;
        pnVar2.isRemoved = pnVar.isRemoved;
        return pnVar2;
    }

    public static CharSequence cloneSpans(CharSequence charSequence, int i, Paint.FontMetricsInt fontMetricsInt, float f) {
        pn[] pnVarArr;
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, spanned.length(), CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0 && ((pnVarArr = (pn[]) spanned.getSpans(0, spanned.length(), pn.class)) == null || pnVarArr.length > 0)) {
            charSequence = new SpannableString(spanned);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                CharacterStyle characterStyle = characterStyleArr[i2];
                if (characterStyle != null && (characterStyle instanceof pn)) {
                    int spanStart = spanned.getSpanStart(characterStyle);
                    int spanEnd = spanned.getSpanEnd(characterStyleArr[i2]);
                    pn pnVar = (pn) characterStyleArr[i2];
                    charSequence.removeSpan(pnVar);
                    pn cloneSpan = cloneSpan(pnVar, fontMetricsInt);
                    if (i != -1) {
                        cloneSpan.cacheType = i;
                    }
                    cloneSpan.scale = pnVar.scale * f;
                    charSequence.setSpan(cloneSpan, spanStart, spanEnd, 33);
                }
            }
        }
        return charSequence;
    }

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, ln lnVar, float f, List<ssa> list, float f2, float f3, float f4, float f5, ColorFilter colorFilter) {
        boolean z;
        float f6;
        float f7;
        ColorFilter colorFilter2;
        if (canvas != null && layout != null && lnVar != null) {
            ArrayList arrayList = lnVar.c;
            if (wx3.m == 0.0f && f == 0.0f) {
                z = false;
            } else {
                canvas.save();
                canvas.translate(0.0f, wx3.m + pm.M(20.0f * f));
                z = true;
            }
            long currentTimeMillis = System.currentTimeMillis();
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                nn nnVar = (nn) arrayList.get(i);
                if (nnVar.a == layout) {
                    ArrayList arrayList2 = nnVar.b;
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        kn knVar = (kn) arrayList2.get(i2);
                        if (knVar != null) {
                            en enVar = knVar.f;
                            if (enVar != null) {
                                enVar.setColorFilter(colorFilter);
                            }
                            pn pnVar = knVar.d;
                            if (pnVar.spanDrawn) {
                                float f8 = pnVar.measuredSize / 2.0f;
                                float f9 = pnVar.lastDrawnCx;
                                float f10 = pnVar.lastDrawnCy;
                                knVar.e.set((int) (f9 - f8), (int) (f10 - f8), (int) (f9 + f8), (int) (f10 + f8));
                                if (list != null && !list.isEmpty() && knVar.w) {
                                    f6 = 0.0f;
                                    f7 = Math.max(0.0f, list.get(0).n);
                                } else {
                                    f6 = 0.0f;
                                    f7 = 1.0f;
                                }
                                knVar.r = f4;
                                knVar.s = f7;
                                if (f2 != f6 || f3 != f6) {
                                    Rect rect = knVar.e;
                                    if (rect.bottom < f2 || rect.top > f3) {
                                        knVar.n = true;
                                    }
                                }
                                knVar.n = false;
                                en enVar2 = knVar.f;
                                int i3 = -1;
                                if (enVar2 == null) {
                                    if (knVar.h != null) {
                                        float extraScale = knVar.d.getExtraScale();
                                        knVar.h.setAlpha((int) (knVar.s * 255.0f * f5));
                                        knVar.h.setBounds(knVar.e);
                                        if (extraScale == 1.0f && !knVar.d.invert) {
                                            knVar.h.draw(canvas);
                                        } else {
                                            canvas.save();
                                            if (!knVar.d.invert) {
                                                i3 = 1;
                                            }
                                            canvas.scale(i3 * extraScale, extraScale, knVar.e.centerX(), knVar.e.centerY());
                                            knVar.h.draw(canvas);
                                            canvas.restore();
                                        }
                                    }
                                } else if (enVar2.k != null) {
                                    if (colorFilter == null) {
                                        colorFilter2 = ave.p3;
                                    } else {
                                        colorFilter2 = colorFilter;
                                    }
                                    enVar2.setColorFilter(colorFilter2);
                                    knVar.f.p(currentTimeMillis);
                                    float extraScale2 = knVar.d.getExtraScale();
                                    if (extraScale2 == 1.0f && !knVar.d.invert) {
                                        en enVar3 = knVar.f;
                                        Rect rect2 = knVar.e;
                                        float f11 = knVar.s * f5;
                                        vm vmVar = enVar3.k;
                                        if (vmVar != null) {
                                            vmVar.h0(rect2);
                                            enVar3.k.setAlpha(f11);
                                            enVar3.k.g(canvas);
                                        }
                                    } else {
                                        canvas.save();
                                        if (!knVar.d.invert) {
                                            i3 = 1;
                                        }
                                        canvas.scale(i3 * extraScale2, extraScale2, knVar.e.centerX(), knVar.e.centerY());
                                        en enVar4 = knVar.f;
                                        Rect rect3 = knVar.e;
                                        float f12 = knVar.s * f5;
                                        vm vmVar2 = enVar4.k;
                                        if (vmVar2 != null) {
                                            vmVar2.h0(rect3);
                                            enVar4.k.setAlpha(f12);
                                            enVar4.k.g(canvas);
                                        }
                                        canvas.restore();
                                    }
                                    pn pnVar2 = knVar.d;
                                    if (pnVar2.moveAnimator != null || pnVar2.scaleAnimator != null) {
                                        knVar.invalidate();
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
            rte[] rteVarArr = (rte[]) ((Spanned) layout.getText()).getSpans(Math.max(0, i), Math.min(layout.getText().length() - 1, i2), rte.class);
            for (int i3 = 0; rteVarArr != null && i3 < rteVarArr.length; i3++) {
                rte rteVar = rteVarArr[i3];
                if (rteVar != null && rteVar.b()) {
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
            if (!(characterStyle instanceof pn) && !(characterStyle instanceof tx3)) {
                spannableStringBuilder.removeSpan(characterStyle);
            }
        }
        return spannableStringBuilder;
    }

    public static void release(View view, LongSparseArray<en> longSparseArray) {
        if (longSparseArray == null) {
            return;
        }
        for (int i = 0; i < longSparseArray.size(); i++) {
            en valueAt = longSparseArray.valueAt(i);
            if (valueAt != null) {
                valueAt.o(view);
            }
        }
        longSparseArray.clear();
    }

    public static ln update(int i, View view, boolean z, ln lnVar, boolean z2, Layout... layoutArr) {
        int i2;
        pn[] pnVarArr;
        kn knVar;
        int i3;
        int i4;
        ln lnVar2 = lnVar;
        Paint.FontMetricsInt fontMetricsInt = null;
        int i5 = 0;
        if (layoutArr != null && layoutArr.length > 0) {
            int i6 = 0;
            while (i6 < layoutArr.length) {
                Layout layout = layoutArr[i6];
                if (layout != null && (layout.getText() instanceof Spanned)) {
                    Spanned spanned = (Spanned) layout.getText();
                    pnVarArr = (pn[]) spanned.getSpans(i5, spanned.length(), pn.class);
                    int i7 = i5;
                    ?? r0 = lnVar2;
                    while (pnVarArr != null && i7 < pnVarArr.length) {
                        pn pnVar = pnVarArr[i7];
                        if (pnVar == null) {
                            i3 = i6;
                        } else {
                            if (z2 && (layout.getText() instanceof Spannable)) {
                                int spanStart = spanned.getSpanStart(pnVar);
                                int spanEnd = spanned.getSpanEnd(pnVar);
                                Spannable spannable = (Spannable) spanned;
                                spannable.removeSpan(pnVar);
                                pnVar = cloneSpan(pnVar, fontMetricsInt);
                                pnVarArr[i7] = pnVar;
                                spannable.setSpan(pnVar, spanStart, spanEnd, 33);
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
                                    if (((kn) arrayList.get(i8)).d == pnVar && ((kn) arrayList.get(i8)).c == layout) {
                                        knVar = (kn) arrayList.get(i8);
                                        break;
                                    }
                                    i8++;
                                } else {
                                    knVar = fontMetricsInt;
                                    break;
                                }
                            }
                            if (knVar == 0) {
                                kn knVar2 = new kn(view, z);
                                knVar2.c = layout;
                                if (pnVar.standard) {
                                    i4 = 8;
                                } else {
                                    i4 = pnVar.cacheType;
                                    if (i4 < 0) {
                                        i4 = i;
                                    }
                                }
                                if (pnVar.documentAbsolutePath != null) {
                                    i3 = i6;
                                    knVar2.f = en.m(zhf.w0, pnVar.getDocumentId(), pnVar.documentAbsolutePath, i4);
                                } else {
                                    i3 = i6;
                                    TLRPC.Document document = pnVar.document;
                                    if (document != null) {
                                        knVar2.f = en.l(zhf.w0, i4, document);
                                    } else {
                                        long j = pnVar.documentId;
                                        if (j != 0) {
                                            knVar2.f = en.m(zhf.w0, j, null, i4);
                                        }
                                    }
                                }
                                int i9 = pnVar.cacheType;
                                if ((i9 == 20 || i9 == 21) && !TextUtils.isEmpty(pnVar.emoji)) {
                                    en enVar = knVar2.f;
                                    String str = pnVar.emoji;
                                    if (enVar != null) {
                                        enVar.q(str);
                                    } else {
                                        knVar2.h = wx3.g(str);
                                    }
                                }
                                knVar2.w = g(layout, spanned.getSpanStart(pnVar), spanned.getSpanEnd(pnVar));
                                knVar2.e = new Rect();
                                knVar2.d = pnVar;
                                arrayList.add(knVar2);
                                HashMap hashMap = r0.b;
                                nn nnVar = (nn) hashMap.get(layout);
                                nn nnVar2 = nnVar;
                                if (nnVar == null) {
                                    ?? obj = new Object();
                                    obj.b = new ArrayList();
                                    obj.a = layout;
                                    hashMap.put(layout, obj);
                                    r0.c.add(obj);
                                    nnVar2 = obj;
                                }
                                nnVar2.b.add(knVar2);
                                en enVar2 = knVar2.f;
                                if (enVar2 != null) {
                                    enVar2.a(knVar2);
                                }
                            } else {
                                i3 = i6;
                                knVar.w = g(layout, spanned.getSpanStart(pnVar), spanned.getSpanEnd(pnVar));
                            }
                        }
                        i7++;
                        i6 = i3;
                        fontMetricsInt = null;
                        i5 = 0;
                        r0 = r0;
                    }
                    i2 = i6;
                    lnVar2 = r0;
                } else {
                    i2 = i6;
                    pnVarArr = null;
                    lnVar2 = lnVar2;
                }
                if (lnVar2 != null) {
                    ArrayList arrayList2 = lnVar2.a;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        if (((kn) arrayList2.get(i10)).c == layout) {
                            pn pnVar2 = ((kn) arrayList2.get(i10)).d;
                            for (int i11 = 0; pnVarArr != null && i11 < pnVarArr.length; i11++) {
                                if (pnVarArr[i11] != pnVar2) {
                                }
                            }
                            lnVar2.b(i10);
                            i10--;
                        }
                        i10++;
                    }
                }
                i6 = i2 + 1;
                fontMetricsInt = null;
                i5 = 0;
            }
            if (lnVar2 != null) {
                ArrayList arrayList3 = lnVar2.a;
                int i12 = 0;
                while (i12 < arrayList3.size()) {
                    Layout layout2 = ((kn) arrayList3.get(i12)).c;
                    int i13 = 0;
                    while (true) {
                        if (i13 < layoutArr.length) {
                            if (layoutArr[i13] != layout2) {
                                i13++;
                            }
                        } else {
                            lnVar2.b(i12);
                            i12--;
                            break;
                        }
                    }
                    i12++;
                }
            }
            return lnVar2;
        } else if (lnVar2 != null) {
            ArrayList arrayList4 = lnVar2.a;
            arrayList4.clear();
            while (arrayList4.size() > 0) {
                lnVar2.b(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn.draw(android.graphics.Canvas, java.lang.CharSequence, int, int, float, int, int, int, android.graphics.Paint):void");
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
                public final pn b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    pn pnVar = this.b;
                    switch (b) {
                        case 0:
                            pnVar.h(valueAnimator2);
                            return;
                        default:
                            pnVar.i(valueAnimator2);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new jn(this, (byte) 0));
            this.scaleAnimator.setDuration(130L);
            this.scaleAnimator.setInterpolator(t43.f);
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
                public final pn b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    pn pnVar = this.b;
                    switch (b) {
                        case 0:
                            pnVar.h(valueAnimator22);
                            return;
                        default:
                            pnVar.i(valueAnimator22);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new jn(this, (byte) 1));
            this.scaleAnimator.setInterpolator(t43.f);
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
            int M = pm.M(8.0f);
            int M2 = pm.M(10.0f);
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
        this.scale = pm.V1(0.2f, 1.0f, floatValue);
        lockPositionChanging = false;
    }

    public final void i(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.extraScale = floatValue;
        this.scale = pm.V1(0.0f, 1.0f, floatValue);
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(this.fontMetrics.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = pm.M(20.0f);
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

    public pn setMinimumLineHeight(int i) {
        this.minimumLineHeight = i;
        return this;
    }

    public pn setPreserveFontMetrics(boolean z) {
        this.preserveFontMetrics = z;
        return this;
    }

    public void setRemoved(Runnable runnable) {
        this.removedAction = runnable;
        this.isRemoved = true;
        this.extraScale = 1.0f;
    }

    public pn setSize(int i) {
        this.size = i;
        return this;
    }

    public void applyFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
    }

    public static void release(View view, ln lnVar) {
        if (lnVar != null) {
            while (lnVar.a.size() > 0) {
                lnVar.b(0);
            }
        }
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt, int i, int i2) {
        this.fontMetrics = fontMetricsInt;
        this.size = i;
        this.cacheType = i2;
    }

    public pn(TLRPC.Document document, float f, Paint.FontMetricsInt fontMetricsInt) {
        this(document.id, f, fontMetricsInt);
        this.document = document;
    }

    public pn(long j, Paint.FontMetricsInt fontMetricsInt) {
        this(j, 1.2f, fontMetricsInt);
    }

    public pn(TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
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

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, ln lnVar, float f, List<ssa> list, float f2, float f3, float f4, float f5) {
        drawAnimatedEmojis(canvas, layout, lnVar, f, list, f2, f3, f4, f5, null);
    }

    public static ln update(int i, View view, ln lnVar, ArrayList<w77> arrayList, boolean z) {
        return update(i, view, false, lnVar, arrayList, z);
    }

    public static ln update(int i, View view, boolean z, ln lnVar, ArrayList<w77> arrayList) {
        return update(i, view, z, lnVar, arrayList, false);
    }

    public static ln update(int i, View view, boolean z, ln lnVar, ArrayList<w77> arrayList, boolean z2) {
        Layout[] layoutArr = new Layout[arrayList == null ? 0 : arrayList.size()];
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                layoutArr[i2] = arrayList.get(i2).e;
            }
        }
        return update(i, view, z, lnVar, z2, layoutArr);
    }

    public static ln update(int i, View view, ln lnVar, Layout... layoutArr) {
        return update(i, view, false, lnVar, layoutArr);
    }

    public static ln update(int i, View view, boolean z, ln lnVar, Layout... layoutArr) {
        return update(i, view, z, lnVar, false, layoutArr);
    }

    public static ln update(int i, View view, ln lnVar, ArrayList<w77> arrayList) {
        return update(i, view, lnVar, arrayList, false);
    }

    public static LongSparseArray<en> update(View view, pn[] pnVarArr, LongSparseArray<en> longSparseArray) {
        return update(0, view, pnVarArr, longSparseArray);
    }

    public static LongSparseArray<en> update(int i, View view, pn[] pnVarArr, LongSparseArray<en> longSparseArray) {
        int i2;
        en m;
        int i3;
        if (pnVarArr == null) {
            return longSparseArray;
        }
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray<>();
        }
        int i4 = 0;
        while (i4 < longSparseArray.size()) {
            long keyAt = longSparseArray.keyAt(i4);
            en enVar = longSparseArray.get(keyAt);
            if (enVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (pn pnVar : pnVarArr) {
                    i3 = (pnVar == null || pnVar.getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                enVar.o(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (pn pnVar2 : pnVarArr) {
            if (pnVar2 != null && longSparseArray.get(pnVar2.getDocumentId()) == null) {
                if (pnVar2.standard) {
                    i2 = 8;
                } else {
                    i2 = pnVar2.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                TLRPC.Document document = pnVar2.document;
                int i5 = zhf.w0;
                if (document != null) {
                    m = en.l(i5, i2, document);
                } else {
                    m = en.m(i5, pnVar2.documentId, null, i2);
                }
                m.b(view);
                longSparseArray.put(pnVar2.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }

    public static LongSparseArray<en> update(View view, ArrayList<pn> arrayList, LongSparseArray<en> longSparseArray) {
        return update(0, view, arrayList, longSparseArray);
    }

    public static LongSparseArray<en> update(int i, View view, ArrayList<pn> arrayList, LongSparseArray<en> longSparseArray) {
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
            en enVar = longSparseArray.get(keyAt);
            if (enVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (i3 = 0; i3 < arrayList.size(); i3 = i3 + 1) {
                    i3 = (arrayList.get(i3) == null || arrayList.get(i3).getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                enVar.b(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            pn pnVar = arrayList.get(i5);
            if (pnVar != null && longSparseArray.get(pnVar.getDocumentId()) == null) {
                if (pnVar.standard) {
                    i2 = 8;
                } else {
                    i2 = pnVar.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                en m = en.m(zhf.w0, pnVar.documentId, null, i2);
                m.b(view);
                longSparseArray.put(pnVar.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }
}
