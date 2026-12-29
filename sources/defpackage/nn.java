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
public class nn extends ReplacementSpan {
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

    public nn(long j, float f, Paint.FontMetricsInt fontMetricsInt) {
        this.extraScale = 1.0f;
        this.full = false;
        this.top = false;
        this.invert = false;
        this.size = nm.M(20.0f);
        this.cacheType = -1;
        this.recordPositions = true;
        this.documentId = j;
        this.scale = f;
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(fontMetricsInt.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = nm.M(20.0f);
            }
        }
    }

    public static void applyFontMetricsForString(CharSequence charSequence, Paint paint) {
        if (charSequence instanceof Spannable) {
            nn[] nnVarArr = (nn[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), nn.class);
            if (nnVarArr != null) {
                for (nn nnVar : nnVarArr) {
                    nnVar.applyFontMetrics(paint.getFontMetricsInt());
                }
            }
        }
    }

    public static nn cloneSpan(nn nnVar, Paint.FontMetricsInt fontMetricsInt) {
        nn nnVar2;
        Paint.FontMetricsInt fontMetricsInt2;
        Paint.FontMetricsInt fontMetricsInt3;
        TLRPC.Document document = nnVar.document;
        if (document != null) {
            float f = nnVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt3 = fontMetricsInt;
            } else {
                fontMetricsInt3 = nnVar.fontMetrics;
            }
            nnVar2 = new nn(document, f, fontMetricsInt3);
        } else {
            long j = nnVar.documentId;
            float f2 = nnVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt2 = fontMetricsInt;
            } else {
                fontMetricsInt2 = nnVar.fontMetrics;
            }
            nnVar2 = new nn(j, f2, fontMetricsInt2);
        }
        if (fontMetricsInt != null) {
            nnVar2.size = nnVar.size;
        }
        nnVar2.standard = nnVar.standard;
        nnVar2.invert = nnVar.invert;
        nnVar2.fromEmojiKeyboard = nnVar.fromEmojiKeyboard;
        nnVar2.isAdded = nnVar.isAdded;
        nnVar2.isRemoved = nnVar.isRemoved;
        return nnVar2;
    }

    public static CharSequence cloneSpans(CharSequence charSequence, int i, Paint.FontMetricsInt fontMetricsInt, float f) {
        nn[] nnVarArr;
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, spanned.length(), CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0 && ((nnVarArr = (nn[]) spanned.getSpans(0, spanned.length(), nn.class)) == null || nnVarArr.length > 0)) {
            charSequence = new SpannableString(spanned);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                CharacterStyle characterStyle = characterStyleArr[i2];
                if (characterStyle != null && (characterStyle instanceof nn)) {
                    int spanStart = spanned.getSpanStart(characterStyle);
                    int spanEnd = spanned.getSpanEnd(characterStyleArr[i2]);
                    nn nnVar = (nn) characterStyleArr[i2];
                    charSequence.removeSpan(nnVar);
                    nn cloneSpan = cloneSpan(nnVar, fontMetricsInt);
                    if (i != -1) {
                        cloneSpan.cacheType = i;
                    }
                    cloneSpan.scale = nnVar.scale * f;
                    charSequence.setSpan(cloneSpan, spanStart, spanEnd, 33);
                }
            }
        }
        return charSequence;
    }

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, jn jnVar, float f, List<kza> list, float f2, float f3, float f4, float f5, ColorFilter colorFilter) {
        boolean z;
        float f6;
        float f7;
        ColorFilter colorFilter2;
        if (canvas != null && layout != null && jnVar != null) {
            ArrayList arrayList = jnVar.c;
            if (oz3.m == 0.0f && f == 0.0f) {
                z = false;
            } else {
                canvas.save();
                canvas.translate(0.0f, oz3.m + nm.M(20.0f * f));
                z = true;
            }
            long currentTimeMillis = System.currentTimeMillis();
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                ln lnVar = (ln) arrayList.get(i);
                if (lnVar.a == layout) {
                    ArrayList arrayList2 = lnVar.b;
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        in inVar = (in) arrayList2.get(i2);
                        if (inVar != null) {
                            cn cnVar = inVar.f;
                            if (cnVar != null) {
                                cnVar.setColorFilter(colorFilter);
                            }
                            nn nnVar = inVar.d;
                            if (nnVar.spanDrawn) {
                                float f8 = nnVar.measuredSize / 2.0f;
                                float f9 = nnVar.lastDrawnCx;
                                float f10 = nnVar.lastDrawnCy;
                                inVar.e.set((int) (f9 - f8), (int) (f10 - f8), (int) (f9 + f8), (int) (f10 + f8));
                                if (list != null && !list.isEmpty() && inVar.w) {
                                    f6 = 0.0f;
                                    f7 = Math.max(0.0f, list.get(0).n);
                                } else {
                                    f6 = 0.0f;
                                    f7 = 1.0f;
                                }
                                inVar.r = f4;
                                inVar.s = f7;
                                if (f2 != f6 || f3 != f6) {
                                    Rect rect = inVar.e;
                                    if (rect.bottom < f2 || rect.top > f3) {
                                        inVar.n = true;
                                    }
                                }
                                inVar.n = false;
                                cn cnVar2 = inVar.f;
                                int i3 = -1;
                                if (cnVar2 == null) {
                                    if (inVar.h != null) {
                                        float extraScale = inVar.d.getExtraScale();
                                        inVar.h.setAlpha((int) (inVar.s * 255.0f * f5));
                                        inVar.h.setBounds(inVar.e);
                                        if (extraScale == 1.0f && !inVar.d.invert) {
                                            inVar.h.draw(canvas);
                                        } else {
                                            canvas.save();
                                            if (!inVar.d.invert) {
                                                i3 = 1;
                                            }
                                            canvas.scale(i3 * extraScale, extraScale, inVar.e.centerX(), inVar.e.centerY());
                                            inVar.h.draw(canvas);
                                            canvas.restore();
                                        }
                                    }
                                } else if (cnVar2.k != null) {
                                    if (colorFilter == null) {
                                        colorFilter2 = yle.p3;
                                    } else {
                                        colorFilter2 = colorFilter;
                                    }
                                    cnVar2.setColorFilter(colorFilter2);
                                    inVar.f.p(currentTimeMillis);
                                    float extraScale2 = inVar.d.getExtraScale();
                                    if (extraScale2 == 1.0f && !inVar.d.invert) {
                                        cn cnVar3 = inVar.f;
                                        Rect rect2 = inVar.e;
                                        float f11 = inVar.s * f5;
                                        tm tmVar = cnVar3.k;
                                        if (tmVar != null) {
                                            tmVar.h0(rect2);
                                            cnVar3.k.setAlpha(f11);
                                            cnVar3.k.g(canvas);
                                        }
                                    } else {
                                        canvas.save();
                                        if (!inVar.d.invert) {
                                            i3 = 1;
                                        }
                                        canvas.scale(i3 * extraScale2, extraScale2, inVar.e.centerX(), inVar.e.centerY());
                                        cn cnVar4 = inVar.f;
                                        Rect rect3 = inVar.e;
                                        float f12 = inVar.s * f5;
                                        tm tmVar2 = cnVar4.k;
                                        if (tmVar2 != null) {
                                            tmVar2.h0(rect3);
                                            cnVar4.k.setAlpha(f12);
                                            cnVar4.k.g(canvas);
                                        }
                                        canvas.restore();
                                    }
                                    nn nnVar2 = inVar.d;
                                    if (nnVar2.moveAnimator != null || nnVar2.scaleAnimator != null) {
                                        inVar.invalidate();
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
            pke[] pkeVarArr = (pke[]) ((Spanned) layout.getText()).getSpans(Math.max(0, i), Math.min(layout.getText().length() - 1, i2), pke.class);
            for (int i3 = 0; pkeVarArr != null && i3 < pkeVarArr.length; i3++) {
                pke pkeVar = pkeVarArr[i3];
                if (pkeVar != null && pkeVar.b()) {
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
            if (!(characterStyle instanceof nn) && !(characterStyle instanceof lz3)) {
                spannableStringBuilder.removeSpan(characterStyle);
            }
        }
        return spannableStringBuilder;
    }

    public static void release(View view, LongSparseArray<cn> longSparseArray) {
        if (longSparseArray == null) {
            return;
        }
        for (int i = 0; i < longSparseArray.size(); i++) {
            cn valueAt = longSparseArray.valueAt(i);
            if (valueAt != null) {
                valueAt.o(view);
            }
        }
        longSparseArray.clear();
    }

    public static jn update(int i, View view, boolean z, jn jnVar, boolean z2, Layout... layoutArr) {
        int i2;
        nn[] nnVarArr;
        in inVar;
        int i3;
        int i4;
        jn jnVar2 = jnVar;
        Paint.FontMetricsInt fontMetricsInt = null;
        int i5 = 0;
        if (layoutArr != null && layoutArr.length > 0) {
            int i6 = 0;
            while (i6 < layoutArr.length) {
                Layout layout = layoutArr[i6];
                if (layout != null && (layout.getText() instanceof Spanned)) {
                    Spanned spanned = (Spanned) layout.getText();
                    nnVarArr = (nn[]) spanned.getSpans(i5, spanned.length(), nn.class);
                    int i7 = i5;
                    ?? r0 = jnVar2;
                    while (nnVarArr != null && i7 < nnVarArr.length) {
                        nn nnVar = nnVarArr[i7];
                        if (nnVar == null) {
                            i3 = i6;
                        } else {
                            if (z2 && (layout.getText() instanceof Spannable)) {
                                int spanStart = spanned.getSpanStart(nnVar);
                                int spanEnd = spanned.getSpanEnd(nnVar);
                                Spannable spannable = (Spannable) spanned;
                                spannable.removeSpan(nnVar);
                                nnVar = cloneSpan(nnVar, fontMetricsInt);
                                nnVarArr[i7] = nnVar;
                                spannable.setSpan(nnVar, spanStart, spanEnd, 33);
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
                                    if (((in) arrayList.get(i8)).d == nnVar && ((in) arrayList.get(i8)).c == layout) {
                                        inVar = (in) arrayList.get(i8);
                                        break;
                                    }
                                    i8++;
                                } else {
                                    inVar = fontMetricsInt;
                                    break;
                                }
                            }
                            if (inVar == 0) {
                                in inVar2 = new in(view, z);
                                inVar2.c = layout;
                                if (nnVar.standard) {
                                    i4 = 8;
                                } else {
                                    i4 = nnVar.cacheType;
                                    if (i4 < 0) {
                                        i4 = i;
                                    }
                                }
                                if (nnVar.documentAbsolutePath != null) {
                                    i3 = i6;
                                    inVar2.f = cn.m(t9f.w0, nnVar.getDocumentId(), nnVar.documentAbsolutePath, i4);
                                } else {
                                    i3 = i6;
                                    TLRPC.Document document = nnVar.document;
                                    if (document != null) {
                                        inVar2.f = cn.l(t9f.w0, i4, document);
                                    } else {
                                        long j = nnVar.documentId;
                                        if (j != 0) {
                                            inVar2.f = cn.m(t9f.w0, j, null, i4);
                                        }
                                    }
                                }
                                int i9 = nnVar.cacheType;
                                if ((i9 == 20 || i9 == 21) && !TextUtils.isEmpty(nnVar.emoji)) {
                                    cn cnVar = inVar2.f;
                                    String str = nnVar.emoji;
                                    if (cnVar != null) {
                                        cnVar.q(str);
                                    } else {
                                        inVar2.h = oz3.g(str);
                                    }
                                }
                                inVar2.w = g(layout, spanned.getSpanStart(nnVar), spanned.getSpanEnd(nnVar));
                                inVar2.e = new Rect();
                                inVar2.d = nnVar;
                                arrayList.add(inVar2);
                                HashMap hashMap = r0.b;
                                ln lnVar = (ln) hashMap.get(layout);
                                ln lnVar2 = lnVar;
                                if (lnVar == null) {
                                    ?? obj = new Object();
                                    obj.b = new ArrayList();
                                    obj.a = layout;
                                    hashMap.put(layout, obj);
                                    r0.c.add(obj);
                                    lnVar2 = obj;
                                }
                                lnVar2.b.add(inVar2);
                                cn cnVar2 = inVar2.f;
                                if (cnVar2 != null) {
                                    cnVar2.a(inVar2);
                                }
                            } else {
                                i3 = i6;
                                inVar.w = g(layout, spanned.getSpanStart(nnVar), spanned.getSpanEnd(nnVar));
                            }
                        }
                        i7++;
                        i6 = i3;
                        fontMetricsInt = null;
                        i5 = 0;
                        r0 = r0;
                    }
                    i2 = i6;
                    jnVar2 = r0;
                } else {
                    i2 = i6;
                    nnVarArr = null;
                    jnVar2 = jnVar2;
                }
                if (jnVar2 != null) {
                    ArrayList arrayList2 = jnVar2.a;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        if (((in) arrayList2.get(i10)).c == layout) {
                            nn nnVar2 = ((in) arrayList2.get(i10)).d;
                            for (int i11 = 0; nnVarArr != null && i11 < nnVarArr.length; i11++) {
                                if (nnVarArr[i11] != nnVar2) {
                                }
                            }
                            jnVar2.b(i10);
                            i10--;
                        }
                        i10++;
                    }
                }
                i6 = i2 + 1;
                fontMetricsInt = null;
                i5 = 0;
            }
            if (jnVar2 != null) {
                ArrayList arrayList3 = jnVar2.a;
                int i12 = 0;
                while (i12 < arrayList3.size()) {
                    Layout layout2 = ((in) arrayList3.get(i12)).c;
                    int i13 = 0;
                    while (true) {
                        if (i13 < layoutArr.length) {
                            if (layoutArr[i13] != layout2) {
                                i13++;
                            }
                        } else {
                            jnVar2.b(i12);
                            i12--;
                            break;
                        }
                    }
                    i12++;
                }
            }
            return jnVar2;
        } else if (jnVar2 != null) {
            ArrayList arrayList4 = jnVar2.a;
            arrayList4.clear();
            while (arrayList4.size() > 0) {
                jnVar2.b(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nn.draw(android.graphics.Canvas, java.lang.CharSequence, int, int, float, int, int, int, android.graphics.Paint):void");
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
                public final nn b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    nn nnVar = this.b;
                    switch (b) {
                        case 0:
                            nnVar.h(valueAnimator2);
                            return;
                        default:
                            nnVar.i(valueAnimator2);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new hn(this, (byte) 0));
            this.scaleAnimator.setDuration(130L);
            this.scaleAnimator.setInterpolator(i63.f);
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
                public final nn b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    nn nnVar = this.b;
                    switch (b) {
                        case 0:
                            nnVar.h(valueAnimator22);
                            return;
                        default:
                            nnVar.i(valueAnimator22);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new hn(this, (byte) 1));
            this.scaleAnimator.setInterpolator(i63.f);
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
            int M = nm.M(8.0f);
            int M2 = nm.M(10.0f);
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
        this.scale = nm.V1(0.2f, 1.0f, floatValue);
        lockPositionChanging = false;
    }

    public final void i(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.extraScale = floatValue;
        this.scale = nm.V1(0.0f, 1.0f, floatValue);
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(this.fontMetrics.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = nm.M(20.0f);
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

    public nn setMinimumLineHeight(int i) {
        this.minimumLineHeight = i;
        return this;
    }

    public nn setPreserveFontMetrics(boolean z) {
        this.preserveFontMetrics = z;
        return this;
    }

    public void setRemoved(Runnable runnable) {
        this.removedAction = runnable;
        this.isRemoved = true;
        this.extraScale = 1.0f;
    }

    public nn setSize(int i) {
        this.size = i;
        return this;
    }

    public void applyFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
    }

    public static void release(View view, jn jnVar) {
        if (jnVar != null) {
            while (jnVar.a.size() > 0) {
                jnVar.b(0);
            }
        }
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt, int i, int i2) {
        this.fontMetrics = fontMetricsInt;
        this.size = i;
        this.cacheType = i2;
    }

    public nn(TLRPC.Document document, float f, Paint.FontMetricsInt fontMetricsInt) {
        this(document.id, f, fontMetricsInt);
        this.document = document;
    }

    public nn(long j, Paint.FontMetricsInt fontMetricsInt) {
        this(j, 1.2f, fontMetricsInt);
    }

    public nn(TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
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

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, jn jnVar, float f, List<kza> list, float f2, float f3, float f4, float f5) {
        drawAnimatedEmojis(canvas, layout, jnVar, f, list, f2, f3, f4, f5, null);
    }

    public static jn update(int i, View view, jn jnVar, ArrayList<zb7> arrayList, boolean z) {
        return update(i, view, false, jnVar, arrayList, z);
    }

    public static jn update(int i, View view, boolean z, jn jnVar, ArrayList<zb7> arrayList) {
        return update(i, view, z, jnVar, arrayList, false);
    }

    public static jn update(int i, View view, boolean z, jn jnVar, ArrayList<zb7> arrayList, boolean z2) {
        Layout[] layoutArr = new Layout[arrayList == null ? 0 : arrayList.size()];
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                layoutArr[i2] = arrayList.get(i2).e;
            }
        }
        return update(i, view, z, jnVar, z2, layoutArr);
    }

    public static jn update(int i, View view, jn jnVar, Layout... layoutArr) {
        return update(i, view, false, jnVar, layoutArr);
    }

    public static jn update(int i, View view, boolean z, jn jnVar, Layout... layoutArr) {
        return update(i, view, z, jnVar, false, layoutArr);
    }

    public static jn update(int i, View view, jn jnVar, ArrayList<zb7> arrayList) {
        return update(i, view, jnVar, arrayList, false);
    }

    public static LongSparseArray<cn> update(View view, nn[] nnVarArr, LongSparseArray<cn> longSparseArray) {
        return update(0, view, nnVarArr, longSparseArray);
    }

    public static LongSparseArray<cn> update(int i, View view, nn[] nnVarArr, LongSparseArray<cn> longSparseArray) {
        int i2;
        cn m;
        int i3;
        if (nnVarArr == null) {
            return longSparseArray;
        }
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray<>();
        }
        int i4 = 0;
        while (i4 < longSparseArray.size()) {
            long keyAt = longSparseArray.keyAt(i4);
            cn cnVar = longSparseArray.get(keyAt);
            if (cnVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (nn nnVar : nnVarArr) {
                    i3 = (nnVar == null || nnVar.getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                cnVar.o(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (nn nnVar2 : nnVarArr) {
            if (nnVar2 != null && longSparseArray.get(nnVar2.getDocumentId()) == null) {
                if (nnVar2.standard) {
                    i2 = 8;
                } else {
                    i2 = nnVar2.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                TLRPC.Document document = nnVar2.document;
                int i5 = t9f.w0;
                if (document != null) {
                    m = cn.l(i5, i2, document);
                } else {
                    m = cn.m(i5, nnVar2.documentId, null, i2);
                }
                m.b(view);
                longSparseArray.put(nnVar2.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }

    public static LongSparseArray<cn> update(View view, ArrayList<nn> arrayList, LongSparseArray<cn> longSparseArray) {
        return update(0, view, arrayList, longSparseArray);
    }

    public static LongSparseArray<cn> update(int i, View view, ArrayList<nn> arrayList, LongSparseArray<cn> longSparseArray) {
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
            cn cnVar = longSparseArray.get(keyAt);
            if (cnVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (i3 = 0; i3 < arrayList.size(); i3 = i3 + 1) {
                    i3 = (arrayList.get(i3) == null || arrayList.get(i3).getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                cnVar.b(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            nn nnVar = arrayList.get(i5);
            if (nnVar != null && longSparseArray.get(nnVar.getDocumentId()) == null) {
                if (nnVar.standard) {
                    i2 = 8;
                } else {
                    i2 = nnVar.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                cn m = cn.m(t9f.w0, nnVar.documentId, null, i2);
                m.b(view);
                longSparseArray.put(nnVar.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }
}
