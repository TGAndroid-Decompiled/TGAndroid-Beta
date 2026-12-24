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
public class co extends ReplacementSpan {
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

    public co(long j, float f, Paint.FontMetricsInt fontMetricsInt) {
        this.extraScale = 1.0f;
        this.full = false;
        this.top = false;
        this.invert = false;
        this.size = cn.M(20.0f);
        this.cacheType = -1;
        this.recordPositions = true;
        this.documentId = j;
        this.scale = f;
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(fontMetricsInt.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = cn.M(20.0f);
            }
        }
    }

    public static void applyFontMetricsForString(CharSequence charSequence, Paint paint) {
        if (charSequence instanceof Spannable) {
            co[] coVarArr = (co[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), co.class);
            if (coVarArr != null) {
                for (co coVar : coVarArr) {
                    coVar.applyFontMetrics(paint.getFontMetricsInt());
                }
            }
        }
    }

    public static co cloneSpan(co coVar, Paint.FontMetricsInt fontMetricsInt) {
        co coVar2;
        Paint.FontMetricsInt fontMetricsInt2;
        Paint.FontMetricsInt fontMetricsInt3;
        TLRPC.Document document = coVar.document;
        if (document != null) {
            float f = coVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt3 = fontMetricsInt;
            } else {
                fontMetricsInt3 = coVar.fontMetrics;
            }
            coVar2 = new co(document, f, fontMetricsInt3);
        } else {
            long j = coVar.documentId;
            float f2 = coVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt2 = fontMetricsInt;
            } else {
                fontMetricsInt2 = coVar.fontMetrics;
            }
            coVar2 = new co(j, f2, fontMetricsInt2);
        }
        if (fontMetricsInt != null) {
            coVar2.size = coVar.size;
        }
        coVar2.fromEmojiKeyboard = coVar.fromEmojiKeyboard;
        coVar2.isAdded = coVar.isAdded;
        coVar2.isRemoved = coVar.isRemoved;
        return coVar2;
    }

    public static CharSequence cloneSpans(CharSequence charSequence, int i, Paint.FontMetricsInt fontMetricsInt, float f) {
        co[] coVarArr;
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, spanned.length(), CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0 && ((coVarArr = (co[]) spanned.getSpans(0, spanned.length(), co.class)) == null || coVarArr.length > 0)) {
            charSequence = new SpannableString(spanned);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                CharacterStyle characterStyle = characterStyleArr[i2];
                if (characterStyle != null && (characterStyle instanceof co)) {
                    int spanStart = spanned.getSpanStart(characterStyle);
                    int spanEnd = spanned.getSpanEnd(characterStyleArr[i2]);
                    co coVar = (co) characterStyleArr[i2];
                    charSequence.removeSpan(coVar);
                    co cloneSpan = cloneSpan(coVar, fontMetricsInt);
                    if (i != -1) {
                        cloneSpan.cacheType = i;
                    }
                    cloneSpan.scale = coVar.scale * f;
                    charSequence.setSpan(cloneSpan, spanStart, spanEnd, 33);
                }
            }
        }
        return charSequence;
    }

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, yn ynVar, float f, List<y8b> list, float f2, float f3, float f4, float f5, ColorFilter colorFilter) {
        boolean z;
        float f6;
        float f7;
        ColorFilter colorFilter2;
        if (canvas != null && layout != null && ynVar != null) {
            ArrayList arrayList = ynVar.c;
            if (u24.m == 0.0f && f == 0.0f) {
                z = false;
            } else {
                canvas.save();
                canvas.translate(0.0f, u24.m + cn.M(20.0f * f));
                z = true;
            }
            long currentTimeMillis = System.currentTimeMillis();
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                ao aoVar = (ao) arrayList.get(i);
                if (aoVar.a == layout) {
                    ArrayList arrayList2 = aoVar.b;
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        xn xnVar = (xn) arrayList2.get(i2);
                        if (xnVar != null) {
                            rn rnVar = xnVar.f;
                            if (rnVar != null) {
                                rnVar.setColorFilter(colorFilter);
                            }
                            co coVar = xnVar.d;
                            if (coVar.spanDrawn) {
                                float f8 = coVar.measuredSize / 2.0f;
                                float f9 = coVar.lastDrawnCx;
                                float f10 = coVar.lastDrawnCy;
                                xnVar.e.set((int) (f9 - f8), (int) (f10 - f8), (int) (f9 + f8), (int) (f10 + f8));
                                if (list != null && !list.isEmpty() && xnVar.w) {
                                    f6 = 0.0f;
                                    f7 = Math.max(0.0f, list.get(0).n);
                                } else {
                                    f6 = 0.0f;
                                    f7 = 1.0f;
                                }
                                xnVar.r = f4;
                                xnVar.s = f7;
                                if (f2 != f6 || f3 != f6) {
                                    Rect rect = xnVar.e;
                                    if (rect.bottom < f2 || rect.top > f3) {
                                        xnVar.n = true;
                                    }
                                }
                                xnVar.n = false;
                                rn rnVar2 = xnVar.f;
                                int i3 = -1;
                                if (rnVar2 == null) {
                                    if (xnVar.h != null) {
                                        float extraScale = xnVar.d.getExtraScale();
                                        xnVar.h.setAlpha((int) (xnVar.s * 255.0f * f5));
                                        xnVar.h.setBounds(xnVar.e);
                                        if (extraScale == 1.0f && !xnVar.d.invert) {
                                            xnVar.h.draw(canvas);
                                        } else {
                                            canvas.save();
                                            if (!xnVar.d.invert) {
                                                i3 = 1;
                                            }
                                            canvas.scale(i3 * extraScale, extraScale, xnVar.e.centerX(), xnVar.e.centerY());
                                            xnVar.h.draw(canvas);
                                            canvas.restore();
                                        }
                                    }
                                } else if (rnVar2.k != null) {
                                    if (colorFilter == null) {
                                        colorFilter2 = l8c.p3;
                                    } else {
                                        colorFilter2 = colorFilter;
                                    }
                                    rnVar2.setColorFilter(colorFilter2);
                                    xnVar.f.p(currentTimeMillis);
                                    float extraScale2 = xnVar.d.getExtraScale();
                                    if (extraScale2 == 1.0f && !xnVar.d.invert) {
                                        rn rnVar3 = xnVar.f;
                                        Rect rect2 = xnVar.e;
                                        float f11 = xnVar.s * f5;
                                        in inVar = rnVar3.k;
                                        if (inVar != null) {
                                            inVar.i0(rect2);
                                            rnVar3.k.setAlpha(f11);
                                            rnVar3.k.g(canvas);
                                        }
                                    } else {
                                        canvas.save();
                                        if (!xnVar.d.invert) {
                                            i3 = 1;
                                        }
                                        canvas.scale(i3 * extraScale2, extraScale2, xnVar.e.centerX(), xnVar.e.centerY());
                                        rn rnVar4 = xnVar.f;
                                        Rect rect3 = xnVar.e;
                                        float f12 = xnVar.s * f5;
                                        in inVar2 = rnVar4.k;
                                        if (inVar2 != null) {
                                            inVar2.i0(rect3);
                                            rnVar4.k.setAlpha(f12);
                                            rnVar4.k.g(canvas);
                                        }
                                        canvas.restore();
                                    }
                                    co coVar2 = xnVar.d;
                                    if (coVar2.moveAnimator != null || coVar2.scaleAnimator != null) {
                                        xnVar.invalidate();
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
            d7c[] d7cVarArr = (d7c[]) ((Spanned) layout.getText()).getSpans(Math.max(0, i), Math.min(layout.getText().length() - 1, i2), d7c.class);
            for (int i3 = 0; d7cVarArr != null && i3 < d7cVarArr.length; i3++) {
                d7c d7cVar = d7cVarArr[i3];
                if (d7cVar != null && d7cVar.b()) {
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
            if (!(characterStyle instanceof co) && !(characterStyle instanceof r24)) {
                spannableStringBuilder.removeSpan(characterStyle);
            }
        }
        return spannableStringBuilder;
    }

    public static void release(View view, LongSparseArray<rn> longSparseArray) {
        if (longSparseArray == null) {
            return;
        }
        for (int i = 0; i < longSparseArray.size(); i++) {
            rn valueAt = longSparseArray.valueAt(i);
            if (valueAt != null) {
                valueAt.o(view);
            }
        }
        longSparseArray.clear();
    }

    public static yn update(int i, View view, boolean z, yn ynVar, boolean z2, Layout... layoutArr) {
        int i2;
        co[] coVarArr;
        xn xnVar;
        int i3;
        int i4;
        yn ynVar2 = ynVar;
        Paint.FontMetricsInt fontMetricsInt = null;
        int i5 = 0;
        if (layoutArr != null && layoutArr.length > 0) {
            int i6 = 0;
            while (i6 < layoutArr.length) {
                Layout layout = layoutArr[i6];
                if (layout != null && (layout.getText() instanceof Spanned)) {
                    Spanned spanned = (Spanned) layout.getText();
                    coVarArr = (co[]) spanned.getSpans(i5, spanned.length(), co.class);
                    int i7 = i5;
                    ?? r0 = ynVar2;
                    while (coVarArr != null && i7 < coVarArr.length) {
                        co coVar = coVarArr[i7];
                        if (coVar == null) {
                            i3 = i6;
                        } else {
                            if (z2 && (layout.getText() instanceof Spannable)) {
                                int spanStart = spanned.getSpanStart(coVar);
                                int spanEnd = spanned.getSpanEnd(coVar);
                                Spannable spannable = (Spannable) spanned;
                                spannable.removeSpan(coVar);
                                coVar = cloneSpan(coVar, fontMetricsInt);
                                coVarArr[i7] = coVar;
                                spannable.setSpan(coVar, spanStart, spanEnd, 33);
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
                                    if (((xn) arrayList.get(i8)).d == coVar && ((xn) arrayList.get(i8)).c == layout) {
                                        xnVar = (xn) arrayList.get(i8);
                                        break;
                                    }
                                    i8++;
                                } else {
                                    xnVar = fontMetricsInt;
                                    break;
                                }
                            }
                            if (xnVar == 0) {
                                xn xnVar2 = new xn(view, z);
                                xnVar2.c = layout;
                                if (coVar.standard) {
                                    i4 = 8;
                                } else {
                                    i4 = coVar.cacheType;
                                    if (i4 < 0) {
                                        i4 = i;
                                    }
                                }
                                if (coVar.documentAbsolutePath != null) {
                                    i3 = i6;
                                    xnVar2.f = rn.m(hwc.w0, coVar.getDocumentId(), coVar.documentAbsolutePath, i4);
                                } else {
                                    i3 = i6;
                                    TLRPC.Document document = coVar.document;
                                    if (document != null) {
                                        xnVar2.f = rn.l(hwc.w0, i4, document);
                                    } else {
                                        long j = coVar.documentId;
                                        if (j != 0) {
                                            xnVar2.f = rn.m(hwc.w0, j, null, i4);
                                        }
                                    }
                                }
                                int i9 = coVar.cacheType;
                                if ((i9 == 20 || i9 == 21) && !TextUtils.isEmpty(coVar.emoji)) {
                                    rn rnVar = xnVar2.f;
                                    String str = coVar.emoji;
                                    if (rnVar != null) {
                                        rnVar.q(str);
                                    } else {
                                        xnVar2.h = u24.g(str);
                                    }
                                }
                                xnVar2.w = g(layout, spanned.getSpanStart(coVar), spanned.getSpanEnd(coVar));
                                xnVar2.e = new Rect();
                                xnVar2.d = coVar;
                                arrayList.add(xnVar2);
                                HashMap hashMap = r0.b;
                                ao aoVar = (ao) hashMap.get(layout);
                                ao aoVar2 = aoVar;
                                if (aoVar == null) {
                                    ?? obj = new Object();
                                    obj.b = new ArrayList();
                                    obj.a = layout;
                                    hashMap.put(layout, obj);
                                    r0.c.add(obj);
                                    aoVar2 = obj;
                                }
                                aoVar2.b.add(xnVar2);
                                rn rnVar2 = xnVar2.f;
                                if (rnVar2 != null) {
                                    rnVar2.a(xnVar2);
                                }
                            } else {
                                i3 = i6;
                                xnVar.w = g(layout, spanned.getSpanStart(coVar), spanned.getSpanEnd(coVar));
                            }
                        }
                        i7++;
                        i6 = i3;
                        fontMetricsInt = null;
                        i5 = 0;
                        r0 = r0;
                    }
                    i2 = i6;
                    ynVar2 = r0;
                } else {
                    i2 = i6;
                    coVarArr = null;
                    ynVar2 = ynVar2;
                }
                if (ynVar2 != null) {
                    ArrayList arrayList2 = ynVar2.a;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        if (((xn) arrayList2.get(i10)).c == layout) {
                            co coVar2 = ((xn) arrayList2.get(i10)).d;
                            for (int i11 = 0; coVarArr != null && i11 < coVarArr.length; i11++) {
                                if (coVarArr[i11] != coVar2) {
                                }
                            }
                            ynVar2.b(i10);
                            i10--;
                        }
                        i10++;
                    }
                }
                i6 = i2 + 1;
                fontMetricsInt = null;
                i5 = 0;
            }
            if (ynVar2 != null) {
                ArrayList arrayList3 = ynVar2.a;
                int i12 = 0;
                while (i12 < arrayList3.size()) {
                    Layout layout2 = ((xn) arrayList3.get(i12)).c;
                    int i13 = 0;
                    while (true) {
                        if (i13 < layoutArr.length) {
                            if (layoutArr[i13] != layout2) {
                                i13++;
                            }
                        } else {
                            ynVar2.b(i12);
                            i12--;
                            break;
                        }
                    }
                    i12++;
                }
            }
            return ynVar2;
        } else if (ynVar2 != null) {
            ArrayList arrayList4 = ynVar2.a;
            arrayList4.clear();
            while (arrayList4.size() > 0) {
                ynVar2.b(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.co.draw(android.graphics.Canvas, java.lang.CharSequence, int, int, float, int, int, int, android.graphics.Paint):void");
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
                public final co b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    co coVar = this.b;
                    switch (b) {
                        case 0:
                            coVar.h(valueAnimator2);
                            return;
                        default:
                            coVar.i(valueAnimator2);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new wn(this, (byte) 0));
            this.scaleAnimator.setDuration(130L);
            this.scaleAnimator.setInterpolator(m93.f);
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
                public final co b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    co coVar = this.b;
                    switch (b) {
                        case 0:
                            coVar.h(valueAnimator22);
                            return;
                        default:
                            coVar.i(valueAnimator22);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new wn(this, (byte) 1));
            this.scaleAnimator.setInterpolator(m93.f);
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
            int M = cn.M(8.0f);
            int M2 = cn.M(10.0f);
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
        this.scale = cn.V1(0.2f, 1.0f, floatValue);
        lockPositionChanging = false;
    }

    public final void i(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.extraScale = floatValue;
        this.scale = cn.V1(0.0f, 1.0f, floatValue);
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(this.fontMetrics.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = cn.M(20.0f);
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

    public co setMinimumLineHeight(int i) {
        this.minimumLineHeight = i;
        return this;
    }

    public co setPreserveFontMetrics(boolean z) {
        this.preserveFontMetrics = z;
        return this;
    }

    public void setRemoved(Runnable runnable) {
        this.removedAction = runnable;
        this.isRemoved = true;
        this.extraScale = 1.0f;
    }

    public co setSize(int i) {
        this.size = i;
        return this;
    }

    public void applyFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
    }

    public static void release(View view, yn ynVar) {
        if (ynVar != null) {
            while (ynVar.a.size() > 0) {
                ynVar.b(0);
            }
        }
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt, int i, int i2) {
        this.fontMetrics = fontMetricsInt;
        this.size = i;
        this.cacheType = i2;
    }

    public co(TLRPC.Document document, float f, Paint.FontMetricsInt fontMetricsInt) {
        this(document.id, f, fontMetricsInt);
        this.document = document;
    }

    public co(long j, Paint.FontMetricsInt fontMetricsInt) {
        this(j, 1.2f, fontMetricsInt);
    }

    public co(TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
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

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, yn ynVar, float f, List<y8b> list, float f2, float f3, float f4, float f5) {
        drawAnimatedEmojis(canvas, layout, ynVar, f, list, f2, f3, f4, f5, null);
    }

    public static yn update(int i, View view, yn ynVar, ArrayList<ci7> arrayList, boolean z) {
        return update(i, view, false, ynVar, arrayList, z);
    }

    public static yn update(int i, View view, boolean z, yn ynVar, ArrayList<ci7> arrayList) {
        return update(i, view, z, ynVar, arrayList, false);
    }

    public static yn update(int i, View view, boolean z, yn ynVar, ArrayList<ci7> arrayList, boolean z2) {
        Layout[] layoutArr = new Layout[arrayList == null ? 0 : arrayList.size()];
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                layoutArr[i2] = arrayList.get(i2).e;
            }
        }
        return update(i, view, z, ynVar, z2, layoutArr);
    }

    public static yn update(int i, View view, yn ynVar, Layout... layoutArr) {
        return update(i, view, false, ynVar, layoutArr);
    }

    public static yn update(int i, View view, boolean z, yn ynVar, Layout... layoutArr) {
        return update(i, view, z, ynVar, false, layoutArr);
    }

    public static yn update(int i, View view, yn ynVar, ArrayList<ci7> arrayList) {
        return update(i, view, ynVar, arrayList, false);
    }

    public static LongSparseArray<rn> update(View view, co[] coVarArr, LongSparseArray<rn> longSparseArray) {
        return update(0, view, coVarArr, longSparseArray);
    }

    public static LongSparseArray<rn> update(int i, View view, co[] coVarArr, LongSparseArray<rn> longSparseArray) {
        int i2;
        rn m;
        int i3;
        if (coVarArr == null) {
            return longSparseArray;
        }
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray<>();
        }
        int i4 = 0;
        while (i4 < longSparseArray.size()) {
            long keyAt = longSparseArray.keyAt(i4);
            rn rnVar = longSparseArray.get(keyAt);
            if (rnVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (co coVar : coVarArr) {
                    i3 = (coVar == null || coVar.getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                rnVar.o(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (co coVar2 : coVarArr) {
            if (coVar2 != null && longSparseArray.get(coVar2.getDocumentId()) == null) {
                if (coVar2.standard) {
                    i2 = 8;
                } else {
                    i2 = coVar2.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                TLRPC.Document document = coVar2.document;
                int i5 = hwc.w0;
                if (document != null) {
                    m = rn.l(i5, i2, document);
                } else {
                    m = rn.m(i5, coVar2.documentId, null, i2);
                }
                m.b(view);
                longSparseArray.put(coVar2.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }

    public static LongSparseArray<rn> update(View view, ArrayList<co> arrayList, LongSparseArray<rn> longSparseArray) {
        return update(0, view, arrayList, longSparseArray);
    }

    public static LongSparseArray<rn> update(int i, View view, ArrayList<co> arrayList, LongSparseArray<rn> longSparseArray) {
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
            rn rnVar = longSparseArray.get(keyAt);
            if (rnVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (i3 = 0; i3 < arrayList.size(); i3 = i3 + 1) {
                    i3 = (arrayList.get(i3) == null || arrayList.get(i3).getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                rnVar.b(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            co coVar = arrayList.get(i5);
            if (coVar != null && longSparseArray.get(coVar.getDocumentId()) == null) {
                if (coVar.standard) {
                    i2 = 8;
                } else {
                    i2 = coVar.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                rn m = rn.m(hwc.w0, coVar.documentId, null, i2);
                m.b(view);
                longSparseArray.put(coVar.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }
}
