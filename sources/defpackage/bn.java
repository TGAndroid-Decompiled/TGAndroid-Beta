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
public class bn extends ReplacementSpan {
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

    public bn(long j, float f, Paint.FontMetricsInt fontMetricsInt) {
        this.extraScale = 1.0f;
        this.full = false;
        this.top = false;
        this.invert = false;
        this.size = bm.M(20.0f);
        this.cacheType = -1;
        this.recordPositions = true;
        this.documentId = j;
        this.scale = f;
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(fontMetricsInt.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = bm.M(20.0f);
            }
        }
    }

    public static void applyFontMetricsForString(CharSequence charSequence, Paint paint) {
        if (charSequence instanceof Spannable) {
            bn[] bnVarArr = (bn[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), bn.class);
            if (bnVarArr != null) {
                for (bn bnVar : bnVarArr) {
                    bnVar.applyFontMetrics(paint.getFontMetricsInt());
                }
            }
        }
    }

    public static bn cloneSpan(bn bnVar, Paint.FontMetricsInt fontMetricsInt) {
        bn bnVar2;
        Paint.FontMetricsInt fontMetricsInt2;
        Paint.FontMetricsInt fontMetricsInt3;
        TLRPC.Document document = bnVar.document;
        if (document != null) {
            float f = bnVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt3 = fontMetricsInt;
            } else {
                fontMetricsInt3 = bnVar.fontMetrics;
            }
            bnVar2 = new bn(document, f, fontMetricsInt3);
        } else {
            long j = bnVar.documentId;
            float f2 = bnVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt2 = fontMetricsInt;
            } else {
                fontMetricsInt2 = bnVar.fontMetrics;
            }
            bnVar2 = new bn(j, f2, fontMetricsInt2);
        }
        if (fontMetricsInt != null) {
            bnVar2.size = bnVar.size;
        }
        bnVar2.fromEmojiKeyboard = bnVar.fromEmojiKeyboard;
        bnVar2.isAdded = bnVar.isAdded;
        bnVar2.isRemoved = bnVar.isRemoved;
        return bnVar2;
    }

    public static CharSequence cloneSpans(CharSequence charSequence, int i, Paint.FontMetricsInt fontMetricsInt, float f) {
        bn[] bnVarArr;
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, spanned.length(), CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0 && ((bnVarArr = (bn[]) spanned.getSpans(0, spanned.length(), bn.class)) == null || bnVarArr.length > 0)) {
            charSequence = new SpannableString(spanned);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                CharacterStyle characterStyle = characterStyleArr[i2];
                if (characterStyle != null && (characterStyle instanceof bn)) {
                    int spanStart = spanned.getSpanStart(characterStyle);
                    int spanEnd = spanned.getSpanEnd(characterStyleArr[i2]);
                    bn bnVar = (bn) characterStyleArr[i2];
                    charSequence.removeSpan(bnVar);
                    bn cloneSpan = cloneSpan(bnVar, fontMetricsInt);
                    if (i != -1) {
                        cloneSpan.cacheType = i;
                    }
                    cloneSpan.scale = bnVar.scale * f;
                    charSequence.setSpan(cloneSpan, spanStart, spanEnd, 33);
                }
            }
        }
        return charSequence;
    }

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, xm xmVar, float f, List<cza> list, float f2, float f3, float f4, float f5, ColorFilter colorFilter) {
        boolean z;
        float f6;
        float f7;
        ColorFilter colorFilter2;
        if (canvas != null && layout != null && xmVar != null) {
            ArrayList arrayList = xmVar.c;
            boolean z2 = false;
            if (qy3.m == 0.0f && f == 0.0f) {
                z = false;
            } else {
                canvas.save();
                canvas.translate(0.0f, qy3.m + bm.M(20.0f * f));
                z = true;
            }
            long currentTimeMillis = System.currentTimeMillis();
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                zm zmVar = (zm) arrayList.get(i);
                if (zmVar.a == layout) {
                    ArrayList arrayList2 = zmVar.b;
                    int i2 = z2 ? 1 : 0;
                    ?? r8 = z2;
                    while (i2 < arrayList2.size()) {
                        wm wmVar = (wm) arrayList2.get(i2);
                        if (wmVar != null) {
                            qm qmVar = wmVar.f;
                            if (qmVar != null) {
                                qmVar.setColorFilter(colorFilter);
                            }
                            bn bnVar = wmVar.d;
                            if (bnVar.spanDrawn) {
                                float f8 = bnVar.measuredSize / 2.0f;
                                float f9 = bnVar.lastDrawnCx;
                                float f10 = bnVar.lastDrawnCy;
                                wmVar.e.set((int) (f9 - f8), (int) (f10 - f8), (int) (f9 + f8), (int) (f10 + f8));
                                if (list != null && !list.isEmpty() && wmVar.w) {
                                    f6 = 0.0f;
                                    f7 = Math.max(0.0f, list.get(r8).n);
                                } else {
                                    f6 = 0.0f;
                                    f7 = 1.0f;
                                }
                                wmVar.r = f4;
                                wmVar.s = f7;
                                if (f2 != f6 || f3 != f6) {
                                    Rect rect = wmVar.e;
                                    if (rect.bottom < f2 || rect.top > f3) {
                                        wmVar.n = true;
                                    }
                                }
                                wmVar.n = r8;
                                qm qmVar2 = wmVar.f;
                                int i3 = -1;
                                if (qmVar2 == null) {
                                    if (wmVar.h != null) {
                                        float extraScale = wmVar.d.getExtraScale();
                                        wmVar.h.setAlpha((int) (wmVar.s * 255.0f * f5));
                                        wmVar.h.setBounds(wmVar.e);
                                        if (extraScale == 1.0f && !wmVar.d.invert) {
                                            wmVar.h.draw(canvas);
                                        } else {
                                            canvas.save();
                                            if (!wmVar.d.invert) {
                                                i3 = 1;
                                            }
                                            canvas.scale(i3 * extraScale, extraScale, wmVar.e.centerX(), wmVar.e.centerY());
                                            wmVar.h.draw(canvas);
                                            canvas.restore();
                                        }
                                    }
                                } else if (qmVar2.k != null) {
                                    if (colorFilter == null) {
                                        colorFilter2 = cyb.p3;
                                    } else {
                                        colorFilter2 = colorFilter;
                                    }
                                    qmVar2.setColorFilter(colorFilter2);
                                    wmVar.f.p(currentTimeMillis);
                                    float extraScale2 = wmVar.d.getExtraScale();
                                    if (extraScale2 == 1.0f && !wmVar.d.invert) {
                                        qm qmVar3 = wmVar.f;
                                        Rect rect2 = wmVar.e;
                                        float f11 = wmVar.s * f5;
                                        hm hmVar = qmVar3.k;
                                        if (hmVar != null) {
                                            hmVar.j0(rect2);
                                            qmVar3.k.setAlpha(f11);
                                            qmVar3.k.h(canvas, null);
                                        }
                                    } else {
                                        canvas.save();
                                        if (!wmVar.d.invert) {
                                            i3 = 1;
                                        }
                                        canvas.scale(i3 * extraScale2, extraScale2, wmVar.e.centerX(), wmVar.e.centerY());
                                        qm qmVar4 = wmVar.f;
                                        Rect rect3 = wmVar.e;
                                        float f12 = wmVar.s * f5;
                                        hm hmVar2 = qmVar4.k;
                                        if (hmVar2 != null) {
                                            hmVar2.j0(rect3);
                                            qmVar4.k.setAlpha(f12);
                                            qmVar4.k.h(canvas, null);
                                        }
                                        canvas.restore();
                                    }
                                    if (wmVar.d.g()) {
                                        wmVar.invalidate();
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
            wwb[] wwbVarArr = (wwb[]) ((Spanned) layout.getText()).getSpans(Math.max(0, i), Math.min(layout.getText().length() - 1, i2), wwb.class);
            for (int i3 = 0; wwbVarArr != null && i3 < wwbVarArr.length; i3++) {
                wwb wwbVar = wwbVarArr[i3];
                if (wwbVar != null && wwbVar.b()) {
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
            if (!(characterStyle instanceof bn) && !(characterStyle instanceof ny3)) {
                spannableStringBuilder.removeSpan(characterStyle);
            }
        }
        return spannableStringBuilder;
    }

    public static void release(View view, LongSparseArray<qm> longSparseArray) {
        if (longSparseArray == null) {
            return;
        }
        for (int i = 0; i < longSparseArray.size(); i++) {
            qm valueAt = longSparseArray.valueAt(i);
            if (valueAt != null) {
                valueAt.o(view);
            }
        }
        longSparseArray.clear();
    }

    public static xm update(int i, View view, boolean z, xm xmVar, boolean z2, Layout... layoutArr) {
        int i2;
        bn[] bnVarArr;
        wm wmVar;
        int i3;
        int i4;
        xm xmVar2 = xmVar;
        Paint.FontMetricsInt fontMetricsInt = null;
        int i5 = 0;
        if (layoutArr != null && layoutArr.length > 0) {
            int i6 = 0;
            while (i6 < layoutArr.length) {
                Layout layout = layoutArr[i6];
                if (layout != null && (layout.getText() instanceof Spanned)) {
                    Spanned spanned = (Spanned) layout.getText();
                    bnVarArr = (bn[]) spanned.getSpans(i5, spanned.length(), bn.class);
                    int i7 = i5;
                    ?? r0 = xmVar2;
                    while (bnVarArr != null && i7 < bnVarArr.length) {
                        bn bnVar = bnVarArr[i7];
                        if (bnVar == null) {
                            i3 = i6;
                        } else {
                            if (z2 && (layout.getText() instanceof Spannable)) {
                                int spanStart = spanned.getSpanStart(bnVar);
                                int spanEnd = spanned.getSpanEnd(bnVar);
                                Spannable spannable = (Spannable) spanned;
                                spannable.removeSpan(bnVar);
                                bnVar = cloneSpan(bnVar, fontMetricsInt);
                                bnVarArr[i7] = bnVar;
                                spannable.setSpan(bnVar, spanStart, spanEnd, 33);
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
                                    if (((wm) arrayList.get(i8)).d == bnVar && ((wm) arrayList.get(i8)).c == layout) {
                                        wmVar = (wm) arrayList.get(i8);
                                        break;
                                    }
                                    i8++;
                                } else {
                                    wmVar = fontMetricsInt;
                                    break;
                                }
                            }
                            if (wmVar == 0) {
                                wm wmVar2 = new wm(view, z);
                                wmVar2.c = layout;
                                if (bnVar.standard) {
                                    i4 = 8;
                                } else {
                                    i4 = bnVar.cacheType;
                                    if (i4 < 0) {
                                        i4 = i;
                                    }
                                }
                                if (bnVar.documentAbsolutePath != null) {
                                    i3 = i6;
                                    wmVar2.f = qm.m(dlc.t0, bnVar.getDocumentId(), bnVar.documentAbsolutePath, i4);
                                } else {
                                    i3 = i6;
                                    TLRPC.Document document = bnVar.document;
                                    if (document != null) {
                                        wmVar2.f = qm.l(dlc.t0, i4, document);
                                    } else {
                                        long j = bnVar.documentId;
                                        if (j != 0) {
                                            wmVar2.f = qm.m(dlc.t0, j, null, i4);
                                        }
                                    }
                                }
                                int i9 = bnVar.cacheType;
                                if ((i9 == 20 || i9 == 21) && !TextUtils.isEmpty(bnVar.emoji)) {
                                    qm qmVar = wmVar2.f;
                                    String str = bnVar.emoji;
                                    if (qmVar != null) {
                                        qmVar.q(str);
                                    } else {
                                        wmVar2.h = qy3.g(str);
                                    }
                                }
                                wmVar2.w = h(layout, spanned.getSpanStart(bnVar), spanned.getSpanEnd(bnVar));
                                wmVar2.e = new Rect();
                                wmVar2.d = bnVar;
                                arrayList.add(wmVar2);
                                HashMap hashMap = r0.b;
                                zm zmVar = (zm) hashMap.get(layout);
                                if (zmVar == null) {
                                    zmVar = new zm(wmVar2.a, layout);
                                    hashMap.put(layout, zmVar);
                                    r0.c.add(zmVar);
                                }
                                zmVar.b.add(wmVar2);
                                zmVar.a();
                                qm qmVar2 = wmVar2.f;
                                if (qmVar2 != null) {
                                    qmVar2.a(wmVar2);
                                }
                            } else {
                                i3 = i6;
                                wmVar.w = h(layout, spanned.getSpanStart(bnVar), spanned.getSpanEnd(bnVar));
                            }
                        }
                        i7++;
                        i6 = i3;
                        fontMetricsInt = null;
                        i5 = 0;
                        r0 = r0;
                    }
                    i2 = i6;
                    xmVar2 = r0;
                } else {
                    i2 = i6;
                    bnVarArr = null;
                    xmVar2 = xmVar2;
                }
                if (xmVar2 != null) {
                    ArrayList arrayList2 = xmVar2.a;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        if (((wm) arrayList2.get(i10)).c == layout) {
                            bn bnVar2 = ((wm) arrayList2.get(i10)).d;
                            for (int i11 = 0; bnVarArr != null && i11 < bnVarArr.length; i11++) {
                                if (bnVarArr[i11] != bnVar2) {
                                }
                            }
                            xmVar2.b(i10);
                            i10--;
                        }
                        i10++;
                    }
                }
                i6 = i2 + 1;
                fontMetricsInt = null;
                i5 = 0;
            }
            if (xmVar2 != null) {
                ArrayList arrayList3 = xmVar2.a;
                int i12 = 0;
                while (i12 < arrayList3.size()) {
                    Layout layout2 = ((wm) arrayList3.get(i12)).c;
                    int i13 = 0;
                    while (true) {
                        if (i13 < layoutArr.length) {
                            if (layoutArr[i13] != layout2) {
                                i13++;
                            }
                        } else {
                            xmVar2.b(i12);
                            i12--;
                            break;
                        }
                    }
                    i12++;
                }
            }
            return xmVar2;
        } else if (xmVar2 != null) {
            ArrayList arrayList4 = xmVar2.a;
            arrayList4.clear();
            while (arrayList4.size() > 0) {
                xmVar2.b(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn.draw(android.graphics.Canvas, java.lang.CharSequence, int, int, float, int, int, int, android.graphics.Paint):void");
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
                public final bn b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    bn bnVar = this.b;
                    switch (b) {
                        case 0:
                            bnVar.i(valueAnimator2);
                            return;
                        default:
                            bnVar.j(valueAnimator2);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new vm(this, (byte) 0));
            this.scaleAnimator.setDuration(130L);
            this.scaleAnimator.setInterpolator(f73.f);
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
                public final bn b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    bn bnVar = this.b;
                    switch (b) {
                        case 0:
                            bnVar.i(valueAnimator22);
                            return;
                        default:
                            bnVar.j(valueAnimator22);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new vm(this, (byte) 1));
            this.scaleAnimator.setInterpolator(f73.f);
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
            int M = bm.M(8.0f);
            int M2 = bm.M(10.0f);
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
        this.scale = bm.U1(0.2f, 1.0f, floatValue);
        lockPositionChanging = false;
    }

    public final void j(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.extraScale = floatValue;
        this.scale = bm.U1(0.0f, 1.0f, floatValue);
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(this.fontMetrics.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = bm.M(20.0f);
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

    public bn setMinimumLineHeight(int i) {
        this.minimumLineHeight = i;
        return this;
    }

    public bn setPreserveFontMetrics(boolean z) {
        this.preserveFontMetrics = z;
        return this;
    }

    public void setRemoved(Runnable runnable) {
        this.removedAction = runnable;
        this.isRemoved = true;
        this.extraScale = 1.0f;
    }

    public bn setSize(int i) {
        this.size = i;
        return this;
    }

    public void applyFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
    }

    public static void release(View view, xm xmVar) {
        if (xmVar != null) {
            while (xmVar.a.size() > 0) {
                xmVar.b(0);
            }
        }
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt, int i, int i2) {
        this.fontMetrics = fontMetricsInt;
        this.size = i;
        this.cacheType = i2;
    }

    public bn(TLRPC.Document document, float f, Paint.FontMetricsInt fontMetricsInt) {
        this(document.id, f, fontMetricsInt);
        this.document = document;
    }

    public bn(long j, Paint.FontMetricsInt fontMetricsInt) {
        this(j, 1.2f, fontMetricsInt);
    }

    public bn(TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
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

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, xm xmVar, float f, List<cza> list, float f2, float f3, float f4, float f5) {
        drawAnimatedEmojis(canvas, layout, xmVar, f, list, f2, f3, f4, f5, null);
    }

    public static xm update(int i, View view, xm xmVar, ArrayList<xa7> arrayList, boolean z) {
        return update(i, view, false, xmVar, arrayList, z);
    }

    public static xm update(int i, View view, boolean z, xm xmVar, ArrayList<xa7> arrayList) {
        return update(i, view, z, xmVar, arrayList, false);
    }

    public static xm update(int i, View view, boolean z, xm xmVar, ArrayList<xa7> arrayList, boolean z2) {
        Layout[] layoutArr = new Layout[arrayList == null ? 0 : arrayList.size()];
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                layoutArr[i2] = arrayList.get(i2).e;
            }
        }
        return update(i, view, z, xmVar, z2, layoutArr);
    }

    public static xm update(int i, View view, xm xmVar, Layout... layoutArr) {
        return update(i, view, false, xmVar, layoutArr);
    }

    public static xm update(int i, View view, boolean z, xm xmVar, Layout... layoutArr) {
        return update(i, view, z, xmVar, false, layoutArr);
    }

    public static xm update(int i, View view, xm xmVar, ArrayList<xa7> arrayList) {
        return update(i, view, xmVar, arrayList, false);
    }

    public static LongSparseArray<qm> update(View view, bn[] bnVarArr, LongSparseArray<qm> longSparseArray) {
        return update(0, view, bnVarArr, longSparseArray);
    }

    public static LongSparseArray<qm> update(int i, View view, bn[] bnVarArr, LongSparseArray<qm> longSparseArray) {
        int i2;
        qm m;
        int i3;
        if (bnVarArr == null) {
            return longSparseArray;
        }
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray<>();
        }
        int i4 = 0;
        while (i4 < longSparseArray.size()) {
            long keyAt = longSparseArray.keyAt(i4);
            qm qmVar = longSparseArray.get(keyAt);
            if (qmVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (bn bnVar : bnVarArr) {
                    i3 = (bnVar == null || bnVar.getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                qmVar.o(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (bn bnVar2 : bnVarArr) {
            if (bnVar2 != null && longSparseArray.get(bnVar2.getDocumentId()) == null) {
                if (bnVar2.standard) {
                    i2 = 8;
                } else {
                    i2 = bnVar2.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                TLRPC.Document document = bnVar2.document;
                int i5 = dlc.t0;
                if (document != null) {
                    m = qm.l(i5, i2, document);
                } else {
                    m = qm.m(i5, bnVar2.documentId, null, i2);
                }
                m.b(view);
                longSparseArray.put(bnVar2.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }

    public static LongSparseArray<qm> update(View view, ArrayList<bn> arrayList, LongSparseArray<qm> longSparseArray) {
        return update(0, view, arrayList, longSparseArray);
    }

    public static LongSparseArray<qm> update(int i, View view, ArrayList<bn> arrayList, LongSparseArray<qm> longSparseArray) {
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
            qm qmVar = longSparseArray.get(keyAt);
            if (qmVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (i3 = 0; i3 < arrayList.size(); i3 = i3 + 1) {
                    i3 = (arrayList.get(i3) == null || arrayList.get(i3).getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                qmVar.b(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            bn bnVar = arrayList.get(i5);
            if (bnVar != null && longSparseArray.get(bnVar.getDocumentId()) == null) {
                if (bnVar.standard) {
                    i2 = 8;
                } else {
                    i2 = bnVar.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                qm m = qm.m(dlc.t0, bnVar.documentId, null, i2);
                m.b(view);
                longSparseArray.put(bnVar.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }
}
