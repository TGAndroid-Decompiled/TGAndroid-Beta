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
public class cn extends ReplacementSpan {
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

    public cn(long j, float f, Paint.FontMetricsInt fontMetricsInt) {
        this.extraScale = 1.0f;
        this.full = false;
        this.top = false;
        this.invert = false;
        this.size = cm.M(20.0f);
        this.cacheType = -1;
        this.recordPositions = true;
        this.documentId = j;
        this.scale = f;
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(fontMetricsInt.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = cm.M(20.0f);
            }
        }
    }

    public static void applyFontMetricsForString(CharSequence charSequence, Paint paint) {
        if (charSequence instanceof Spannable) {
            cn[] cnVarArr = (cn[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), cn.class);
            if (cnVarArr != null) {
                for (cn cnVar : cnVarArr) {
                    cnVar.applyFontMetrics(paint.getFontMetricsInt());
                }
            }
        }
    }

    public static cn cloneSpan(cn cnVar, Paint.FontMetricsInt fontMetricsInt) {
        cn cnVar2;
        Paint.FontMetricsInt fontMetricsInt2;
        Paint.FontMetricsInt fontMetricsInt3;
        TLRPC.Document document = cnVar.document;
        if (document != null) {
            float f = cnVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt3 = fontMetricsInt;
            } else {
                fontMetricsInt3 = cnVar.fontMetrics;
            }
            cnVar2 = new cn(document, f, fontMetricsInt3);
        } else {
            long j = cnVar.documentId;
            float f2 = cnVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt2 = fontMetricsInt;
            } else {
                fontMetricsInt2 = cnVar.fontMetrics;
            }
            cnVar2 = new cn(j, f2, fontMetricsInt2);
        }
        if (fontMetricsInt != null) {
            cnVar2.size = cnVar.size;
        }
        cnVar2.fromEmojiKeyboard = cnVar.fromEmojiKeyboard;
        cnVar2.isAdded = cnVar.isAdded;
        cnVar2.isRemoved = cnVar.isRemoved;
        return cnVar2;
    }

    public static CharSequence cloneSpans(CharSequence charSequence, int i, Paint.FontMetricsInt fontMetricsInt, float f) {
        cn[] cnVarArr;
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, spanned.length(), CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0 && ((cnVarArr = (cn[]) spanned.getSpans(0, spanned.length(), cn.class)) == null || cnVarArr.length > 0)) {
            charSequence = new SpannableString(spanned);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                CharacterStyle characterStyle = characterStyleArr[i2];
                if (characterStyle != null && (characterStyle instanceof cn)) {
                    int spanStart = spanned.getSpanStart(characterStyle);
                    int spanEnd = spanned.getSpanEnd(characterStyleArr[i2]);
                    cn cnVar = (cn) characterStyleArr[i2];
                    charSequence.removeSpan(cnVar);
                    cn cloneSpan = cloneSpan(cnVar, fontMetricsInt);
                    if (i != -1) {
                        cloneSpan.cacheType = i;
                    }
                    cloneSpan.scale = cnVar.scale * f;
                    charSequence.setSpan(cloneSpan, spanStart, spanEnd, 33);
                }
            }
        }
        return charSequence;
    }

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, ym ymVar, float f, List<b7b> list, float f2, float f3, float f4, float f5, ColorFilter colorFilter) {
        boolean z;
        float f6;
        float f7;
        ColorFilter colorFilter2;
        if (canvas != null && layout != null && ymVar != null) {
            ArrayList arrayList = ymVar.c;
            if (m14.m == 0.0f && f == 0.0f) {
                z = false;
            } else {
                canvas.save();
                canvas.translate(0.0f, m14.m + cm.M(20.0f * f));
                z = true;
            }
            long currentTimeMillis = System.currentTimeMillis();
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                an anVar = (an) arrayList.get(i);
                if (anVar.a == layout) {
                    ArrayList arrayList2 = anVar.b;
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        xm xmVar = (xm) arrayList2.get(i2);
                        if (xmVar != null) {
                            rm rmVar = xmVar.f;
                            if (rmVar != null) {
                                rmVar.setColorFilter(colorFilter);
                            }
                            cn cnVar = xmVar.d;
                            if (cnVar.spanDrawn) {
                                float f8 = cnVar.measuredSize / 2.0f;
                                float f9 = cnVar.lastDrawnCx;
                                float f10 = cnVar.lastDrawnCy;
                                xmVar.e.set((int) (f9 - f8), (int) (f10 - f8), (int) (f9 + f8), (int) (f10 + f8));
                                if (list != null && !list.isEmpty() && xmVar.w) {
                                    f6 = 0.0f;
                                    f7 = Math.max(0.0f, list.get(0).n);
                                } else {
                                    f6 = 0.0f;
                                    f7 = 1.0f;
                                }
                                xmVar.r = f4;
                                xmVar.s = f7;
                                if (f2 != f6 || f3 != f6) {
                                    Rect rect = xmVar.e;
                                    if (rect.bottom < f2 || rect.top > f3) {
                                        xmVar.n = true;
                                    }
                                }
                                xmVar.n = false;
                                rm rmVar2 = xmVar.f;
                                int i3 = -1;
                                if (rmVar2 == null) {
                                    if (xmVar.h != null) {
                                        float extraScale = xmVar.d.getExtraScale();
                                        xmVar.h.setAlpha((int) (xmVar.s * 255.0f * f5));
                                        xmVar.h.setBounds(xmVar.e);
                                        if (extraScale == 1.0f && !xmVar.d.invert) {
                                            xmVar.h.draw(canvas);
                                        } else {
                                            canvas.save();
                                            if (!xmVar.d.invert) {
                                                i3 = 1;
                                            }
                                            canvas.scale(i3 * extraScale, extraScale, xmVar.e.centerX(), xmVar.e.centerY());
                                            xmVar.h.draw(canvas);
                                            canvas.restore();
                                        }
                                    }
                                } else if (rmVar2.k != null) {
                                    if (colorFilter == null) {
                                        colorFilter2 = j6c.p3;
                                    } else {
                                        colorFilter2 = colorFilter;
                                    }
                                    rmVar2.setColorFilter(colorFilter2);
                                    xmVar.f.p(currentTimeMillis);
                                    float extraScale2 = xmVar.d.getExtraScale();
                                    if (extraScale2 == 1.0f && !xmVar.d.invert) {
                                        rm rmVar3 = xmVar.f;
                                        Rect rect2 = xmVar.e;
                                        float f11 = xmVar.s * f5;
                                        im imVar = rmVar3.k;
                                        if (imVar != null) {
                                            imVar.i0(rect2);
                                            rmVar3.k.setAlpha(f11);
                                            rmVar3.k.g(canvas);
                                        }
                                    } else {
                                        canvas.save();
                                        if (!xmVar.d.invert) {
                                            i3 = 1;
                                        }
                                        canvas.scale(i3 * extraScale2, extraScale2, xmVar.e.centerX(), xmVar.e.centerY());
                                        rm rmVar4 = xmVar.f;
                                        Rect rect3 = xmVar.e;
                                        float f12 = xmVar.s * f5;
                                        im imVar2 = rmVar4.k;
                                        if (imVar2 != null) {
                                            imVar2.i0(rect3);
                                            rmVar4.k.setAlpha(f12);
                                            rmVar4.k.g(canvas);
                                        }
                                        canvas.restore();
                                    }
                                    cn cnVar2 = xmVar.d;
                                    if (cnVar2.moveAnimator != null || cnVar2.scaleAnimator != null) {
                                        xmVar.invalidate();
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
            b5c[] b5cVarArr = (b5c[]) ((Spanned) layout.getText()).getSpans(Math.max(0, i), Math.min(layout.getText().length() - 1, i2), b5c.class);
            for (int i3 = 0; b5cVarArr != null && i3 < b5cVarArr.length; i3++) {
                b5c b5cVar = b5cVarArr[i3];
                if (b5cVar != null && b5cVar.b()) {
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
            if (!(characterStyle instanceof cn) && !(characterStyle instanceof j14)) {
                spannableStringBuilder.removeSpan(characterStyle);
            }
        }
        return spannableStringBuilder;
    }

    public static void release(View view, LongSparseArray<rm> longSparseArray) {
        if (longSparseArray == null) {
            return;
        }
        for (int i = 0; i < longSparseArray.size(); i++) {
            rm valueAt = longSparseArray.valueAt(i);
            if (valueAt != null) {
                valueAt.o(view);
            }
        }
        longSparseArray.clear();
    }

    public static ym update(int i, View view, boolean z, ym ymVar, boolean z2, Layout... layoutArr) {
        int i2;
        cn[] cnVarArr;
        xm xmVar;
        int i3;
        int i4;
        ym ymVar2 = ymVar;
        Paint.FontMetricsInt fontMetricsInt = null;
        int i5 = 0;
        if (layoutArr != null && layoutArr.length > 0) {
            int i6 = 0;
            while (i6 < layoutArr.length) {
                Layout layout = layoutArr[i6];
                if (layout != null && (layout.getText() instanceof Spanned)) {
                    Spanned spanned = (Spanned) layout.getText();
                    cnVarArr = (cn[]) spanned.getSpans(i5, spanned.length(), cn.class);
                    int i7 = i5;
                    ?? r0 = ymVar2;
                    while (cnVarArr != null && i7 < cnVarArr.length) {
                        cn cnVar = cnVarArr[i7];
                        if (cnVar == null) {
                            i3 = i6;
                        } else {
                            if (z2 && (layout.getText() instanceof Spannable)) {
                                int spanStart = spanned.getSpanStart(cnVar);
                                int spanEnd = spanned.getSpanEnd(cnVar);
                                Spannable spannable = (Spannable) spanned;
                                spannable.removeSpan(cnVar);
                                cnVar = cloneSpan(cnVar, fontMetricsInt);
                                cnVarArr[i7] = cnVar;
                                spannable.setSpan(cnVar, spanStart, spanEnd, 33);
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
                                    if (((xm) arrayList.get(i8)).d == cnVar && ((xm) arrayList.get(i8)).c == layout) {
                                        xmVar = (xm) arrayList.get(i8);
                                        break;
                                    }
                                    i8++;
                                } else {
                                    xmVar = fontMetricsInt;
                                    break;
                                }
                            }
                            if (xmVar == 0) {
                                xm xmVar2 = new xm(view, z);
                                xmVar2.c = layout;
                                if (cnVar.standard) {
                                    i4 = 8;
                                } else {
                                    i4 = cnVar.cacheType;
                                    if (i4 < 0) {
                                        i4 = i;
                                    }
                                }
                                if (cnVar.documentAbsolutePath != null) {
                                    i3 = i6;
                                    xmVar2.f = rm.m(ztc.w0, cnVar.getDocumentId(), cnVar.documentAbsolutePath, i4);
                                } else {
                                    i3 = i6;
                                    TLRPC.Document document = cnVar.document;
                                    if (document != null) {
                                        xmVar2.f = rm.l(ztc.w0, i4, document);
                                    } else {
                                        long j = cnVar.documentId;
                                        if (j != 0) {
                                            xmVar2.f = rm.m(ztc.w0, j, null, i4);
                                        }
                                    }
                                }
                                int i9 = cnVar.cacheType;
                                if ((i9 == 20 || i9 == 21) && !TextUtils.isEmpty(cnVar.emoji)) {
                                    rm rmVar = xmVar2.f;
                                    String str = cnVar.emoji;
                                    if (rmVar != null) {
                                        rmVar.q(str);
                                    } else {
                                        xmVar2.h = m14.g(str);
                                    }
                                }
                                xmVar2.w = g(layout, spanned.getSpanStart(cnVar), spanned.getSpanEnd(cnVar));
                                xmVar2.e = new Rect();
                                xmVar2.d = cnVar;
                                arrayList.add(xmVar2);
                                HashMap hashMap = r0.b;
                                an anVar = (an) hashMap.get(layout);
                                an anVar2 = anVar;
                                if (anVar == null) {
                                    ?? obj = new Object();
                                    obj.b = new ArrayList();
                                    obj.a = layout;
                                    hashMap.put(layout, obj);
                                    r0.c.add(obj);
                                    anVar2 = obj;
                                }
                                anVar2.b.add(xmVar2);
                                rm rmVar2 = xmVar2.f;
                                if (rmVar2 != null) {
                                    rmVar2.a(xmVar2);
                                }
                            } else {
                                i3 = i6;
                                xmVar.w = g(layout, spanned.getSpanStart(cnVar), spanned.getSpanEnd(cnVar));
                            }
                        }
                        i7++;
                        i6 = i3;
                        fontMetricsInt = null;
                        i5 = 0;
                        r0 = r0;
                    }
                    i2 = i6;
                    ymVar2 = r0;
                } else {
                    i2 = i6;
                    cnVarArr = null;
                    ymVar2 = ymVar2;
                }
                if (ymVar2 != null) {
                    ArrayList arrayList2 = ymVar2.a;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        if (((xm) arrayList2.get(i10)).c == layout) {
                            cn cnVar2 = ((xm) arrayList2.get(i10)).d;
                            for (int i11 = 0; cnVarArr != null && i11 < cnVarArr.length; i11++) {
                                if (cnVarArr[i11] != cnVar2) {
                                }
                            }
                            ymVar2.b(i10);
                            i10--;
                        }
                        i10++;
                    }
                }
                i6 = i2 + 1;
                fontMetricsInt = null;
                i5 = 0;
            }
            if (ymVar2 != null) {
                ArrayList arrayList3 = ymVar2.a;
                int i12 = 0;
                while (i12 < arrayList3.size()) {
                    Layout layout2 = ((xm) arrayList3.get(i12)).c;
                    int i13 = 0;
                    while (true) {
                        if (i13 < layoutArr.length) {
                            if (layoutArr[i13] != layout2) {
                                i13++;
                            }
                        } else {
                            ymVar2.b(i12);
                            i12--;
                            break;
                        }
                    }
                    i12++;
                }
            }
            return ymVar2;
        } else if (ymVar2 != null) {
            ArrayList arrayList4 = ymVar2.a;
            arrayList4.clear();
            while (arrayList4.size() > 0) {
                ymVar2.b(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn.draw(android.graphics.Canvas, java.lang.CharSequence, int, int, float, int, int, int, android.graphics.Paint):void");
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
                public final cn b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    cn cnVar = this.b;
                    switch (b) {
                        case 0:
                            cnVar.h(valueAnimator2);
                            return;
                        default:
                            cnVar.i(valueAnimator2);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new wm(this, (byte) 0));
            this.scaleAnimator.setDuration(130L);
            this.scaleAnimator.setInterpolator(i83.f);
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
                public final cn b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    cn cnVar = this.b;
                    switch (b) {
                        case 0:
                            cnVar.h(valueAnimator22);
                            return;
                        default:
                            cnVar.i(valueAnimator22);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new wm(this, (byte) 1));
            this.scaleAnimator.setInterpolator(i83.f);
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
            int M = cm.M(8.0f);
            int M2 = cm.M(10.0f);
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
        this.scale = cm.U1(0.2f, 1.0f, floatValue);
        lockPositionChanging = false;
    }

    public final void i(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.extraScale = floatValue;
        this.scale = cm.U1(0.0f, 1.0f, floatValue);
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(this.fontMetrics.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = cm.M(20.0f);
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

    public cn setMinimumLineHeight(int i) {
        this.minimumLineHeight = i;
        return this;
    }

    public cn setPreserveFontMetrics(boolean z) {
        this.preserveFontMetrics = z;
        return this;
    }

    public void setRemoved(Runnable runnable) {
        this.removedAction = runnable;
        this.isRemoved = true;
        this.extraScale = 1.0f;
    }

    public cn setSize(int i) {
        this.size = i;
        return this;
    }

    public void applyFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
    }

    public static void release(View view, ym ymVar) {
        if (ymVar != null) {
            while (ymVar.a.size() > 0) {
                ymVar.b(0);
            }
        }
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt, int i, int i2) {
        this.fontMetrics = fontMetricsInt;
        this.size = i;
        this.cacheType = i2;
    }

    public cn(TLRPC.Document document, float f, Paint.FontMetricsInt fontMetricsInt) {
        this(document.id, f, fontMetricsInt);
        this.document = document;
    }

    public cn(long j, Paint.FontMetricsInt fontMetricsInt) {
        this(j, 1.2f, fontMetricsInt);
    }

    public cn(TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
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

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, ym ymVar, float f, List<b7b> list, float f2, float f3, float f4, float f5) {
        drawAnimatedEmojis(canvas, layout, ymVar, f, list, f2, f3, f4, f5, null);
    }

    public static ym update(int i, View view, ym ymVar, ArrayList<rg7> arrayList, boolean z) {
        return update(i, view, false, ymVar, arrayList, z);
    }

    public static ym update(int i, View view, boolean z, ym ymVar, ArrayList<rg7> arrayList) {
        return update(i, view, z, ymVar, arrayList, false);
    }

    public static ym update(int i, View view, boolean z, ym ymVar, ArrayList<rg7> arrayList, boolean z2) {
        Layout[] layoutArr = new Layout[arrayList == null ? 0 : arrayList.size()];
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                layoutArr[i2] = arrayList.get(i2).e;
            }
        }
        return update(i, view, z, ymVar, z2, layoutArr);
    }

    public static ym update(int i, View view, ym ymVar, Layout... layoutArr) {
        return update(i, view, false, ymVar, layoutArr);
    }

    public static ym update(int i, View view, boolean z, ym ymVar, Layout... layoutArr) {
        return update(i, view, z, ymVar, false, layoutArr);
    }

    public static ym update(int i, View view, ym ymVar, ArrayList<rg7> arrayList) {
        return update(i, view, ymVar, arrayList, false);
    }

    public static LongSparseArray<rm> update(View view, cn[] cnVarArr, LongSparseArray<rm> longSparseArray) {
        return update(0, view, cnVarArr, longSparseArray);
    }

    public static LongSparseArray<rm> update(int i, View view, cn[] cnVarArr, LongSparseArray<rm> longSparseArray) {
        int i2;
        rm m;
        int i3;
        if (cnVarArr == null) {
            return longSparseArray;
        }
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray<>();
        }
        int i4 = 0;
        while (i4 < longSparseArray.size()) {
            long keyAt = longSparseArray.keyAt(i4);
            rm rmVar = longSparseArray.get(keyAt);
            if (rmVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (cn cnVar : cnVarArr) {
                    i3 = (cnVar == null || cnVar.getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                rmVar.o(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (cn cnVar2 : cnVarArr) {
            if (cnVar2 != null && longSparseArray.get(cnVar2.getDocumentId()) == null) {
                if (cnVar2.standard) {
                    i2 = 8;
                } else {
                    i2 = cnVar2.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                TLRPC.Document document = cnVar2.document;
                int i5 = ztc.w0;
                if (document != null) {
                    m = rm.l(i5, i2, document);
                } else {
                    m = rm.m(i5, cnVar2.documentId, null, i2);
                }
                m.b(view);
                longSparseArray.put(cnVar2.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }

    public static LongSparseArray<rm> update(View view, ArrayList<cn> arrayList, LongSparseArray<rm> longSparseArray) {
        return update(0, view, arrayList, longSparseArray);
    }

    public static LongSparseArray<rm> update(int i, View view, ArrayList<cn> arrayList, LongSparseArray<rm> longSparseArray) {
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
            rm rmVar = longSparseArray.get(keyAt);
            if (rmVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (i3 = 0; i3 < arrayList.size(); i3 = i3 + 1) {
                    i3 = (arrayList.get(i3) == null || arrayList.get(i3).getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                rmVar.b(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            cn cnVar = arrayList.get(i5);
            if (cnVar != null && longSparseArray.get(cnVar.getDocumentId()) == null) {
                if (cnVar.standard) {
                    i2 = 8;
                } else {
                    i2 = cnVar.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                rm m = rm.m(ztc.w0, cnVar.documentId, null, i2);
                m.b(view);
                longSparseArray.put(cnVar.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }
}
