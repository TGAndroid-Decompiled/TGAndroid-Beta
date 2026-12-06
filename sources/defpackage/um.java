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
public class um extends ReplacementSpan {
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

    public um(long j, float f, Paint.FontMetricsInt fontMetricsInt) {
        this.extraScale = 1.0f;
        this.full = false;
        this.top = false;
        this.invert = false;
        this.size = ul.M(20.0f);
        this.cacheType = -1;
        this.recordPositions = true;
        this.documentId = j;
        this.scale = f;
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(fontMetricsInt.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = ul.M(20.0f);
            }
        }
    }

    public static void applyFontMetricsForString(CharSequence charSequence, Paint paint) {
        if (charSequence instanceof Spannable) {
            um[] umVarArr = (um[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), um.class);
            if (umVarArr != null) {
                for (um umVar : umVarArr) {
                    umVar.applyFontMetrics(paint.getFontMetricsInt());
                }
            }
        }
    }

    public static um cloneSpan(um umVar, Paint.FontMetricsInt fontMetricsInt) {
        um umVar2;
        Paint.FontMetricsInt fontMetricsInt2;
        Paint.FontMetricsInt fontMetricsInt3;
        TLRPC.Document document = umVar.document;
        if (document != null) {
            float f = umVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt3 = fontMetricsInt;
            } else {
                fontMetricsInt3 = umVar.fontMetrics;
            }
            umVar2 = new um(document, f, fontMetricsInt3);
        } else {
            long j = umVar.documentId;
            float f2 = umVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt2 = fontMetricsInt;
            } else {
                fontMetricsInt2 = umVar.fontMetrics;
            }
            umVar2 = new um(j, f2, fontMetricsInt2);
        }
        if (fontMetricsInt != null) {
            umVar2.size = umVar.size;
        }
        umVar2.fromEmojiKeyboard = umVar.fromEmojiKeyboard;
        umVar2.isAdded = umVar.isAdded;
        umVar2.isRemoved = umVar.isRemoved;
        return umVar2;
    }

    public static CharSequence cloneSpans(CharSequence charSequence, int i, Paint.FontMetricsInt fontMetricsInt, float f) {
        um[] umVarArr;
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, spanned.length(), CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0 && ((umVarArr = (um[]) spanned.getSpans(0, spanned.length(), um.class)) == null || umVarArr.length > 0)) {
            charSequence = new SpannableString(spanned);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                CharacterStyle characterStyle = characterStyleArr[i2];
                if (characterStyle != null && (characterStyle instanceof um)) {
                    int spanStart = spanned.getSpanStart(characterStyle);
                    int spanEnd = spanned.getSpanEnd(characterStyleArr[i2]);
                    um umVar = (um) characterStyleArr[i2];
                    charSequence.removeSpan(umVar);
                    um cloneSpan = cloneSpan(umVar, fontMetricsInt);
                    if (i != -1) {
                        cloneSpan.cacheType = i;
                    }
                    cloneSpan.scale = umVar.scale * f;
                    charSequence.setSpan(cloneSpan, spanStart, spanEnd, 33);
                }
            }
        }
        return charSequence;
    }

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, qm qmVar, float f, List<axa> list, float f2, float f3, float f4, float f5, ColorFilter colorFilter) {
        boolean z;
        float f6;
        float f7;
        ColorFilter colorFilter2;
        if (canvas != null && layout != null && qmVar != null) {
            ArrayList arrayList = qmVar.c;
            boolean z2 = false;
            if (yx3.m == 0.0f && f == 0.0f) {
                z = false;
            } else {
                canvas.save();
                canvas.translate(0.0f, yx3.m + ul.M(20.0f * f));
                z = true;
            }
            long currentTimeMillis = System.currentTimeMillis();
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                sm smVar = (sm) arrayList.get(i);
                if (smVar.a == layout) {
                    ArrayList arrayList2 = smVar.b;
                    int i2 = z2 ? 1 : 0;
                    ?? r8 = z2;
                    while (i2 < arrayList2.size()) {
                        pm pmVar = (pm) arrayList2.get(i2);
                        if (pmVar != null) {
                            jm jmVar = pmVar.f;
                            if (jmVar != null) {
                                jmVar.setColorFilter(colorFilter);
                            }
                            um umVar = pmVar.d;
                            if (umVar.spanDrawn) {
                                float f8 = umVar.measuredSize / 2.0f;
                                float f9 = umVar.lastDrawnCx;
                                float f10 = umVar.lastDrawnCy;
                                pmVar.e.set((int) (f9 - f8), (int) (f10 - f8), (int) (f9 + f8), (int) (f10 + f8));
                                if (list != null && !list.isEmpty() && pmVar.w) {
                                    f6 = 0.0f;
                                    f7 = Math.max(0.0f, list.get(r8).n);
                                } else {
                                    f6 = 0.0f;
                                    f7 = 1.0f;
                                }
                                pmVar.r = f4;
                                pmVar.s = f7;
                                if (f2 != f6 || f3 != f6) {
                                    Rect rect = pmVar.e;
                                    if (rect.bottom < f2 || rect.top > f3) {
                                        pmVar.n = true;
                                    }
                                }
                                pmVar.n = r8;
                                jm jmVar2 = pmVar.f;
                                int i3 = -1;
                                if (jmVar2 == null) {
                                    if (pmVar.h != null) {
                                        float extraScale = pmVar.d.getExtraScale();
                                        pmVar.h.setAlpha((int) (pmVar.s * 255.0f * f5));
                                        pmVar.h.setBounds(pmVar.e);
                                        if (extraScale == 1.0f && !pmVar.d.invert) {
                                            pmVar.h.draw(canvas);
                                        } else {
                                            canvas.save();
                                            if (!pmVar.d.invert) {
                                                i3 = 1;
                                            }
                                            canvas.scale(i3 * extraScale, extraScale, pmVar.e.centerX(), pmVar.e.centerY());
                                            pmVar.h.draw(canvas);
                                            canvas.restore();
                                        }
                                    }
                                } else if (jmVar2.k != null) {
                                    if (colorFilter == null) {
                                        colorFilter2 = svb.v3;
                                    } else {
                                        colorFilter2 = colorFilter;
                                    }
                                    jmVar2.setColorFilter(colorFilter2);
                                    pmVar.f.p(currentTimeMillis);
                                    float extraScale2 = pmVar.d.getExtraScale();
                                    if (extraScale2 == 1.0f && !pmVar.d.invert) {
                                        jm jmVar3 = pmVar.f;
                                        Rect rect2 = pmVar.e;
                                        float f11 = pmVar.s * f5;
                                        am amVar = jmVar3.k;
                                        if (amVar != null) {
                                            amVar.j0(rect2);
                                            jmVar3.k.setAlpha(f11);
                                            jmVar3.k.h(canvas, null);
                                        }
                                    } else {
                                        canvas.save();
                                        if (!pmVar.d.invert) {
                                            i3 = 1;
                                        }
                                        canvas.scale(i3 * extraScale2, extraScale2, pmVar.e.centerX(), pmVar.e.centerY());
                                        jm jmVar4 = pmVar.f;
                                        Rect rect3 = pmVar.e;
                                        float f12 = pmVar.s * f5;
                                        am amVar2 = jmVar4.k;
                                        if (amVar2 != null) {
                                            amVar2.j0(rect3);
                                            jmVar4.k.setAlpha(f12);
                                            jmVar4.k.h(canvas, null);
                                        }
                                        canvas.restore();
                                    }
                                    if (pmVar.d.g()) {
                                        pmVar.invalidate();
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
            kub[] kubVarArr = (kub[]) ((Spanned) layout.getText()).getSpans(Math.max(0, i), Math.min(layout.getText().length() - 1, i2), kub.class);
            for (int i3 = 0; kubVarArr != null && i3 < kubVarArr.length; i3++) {
                kub kubVar = kubVarArr[i3];
                if (kubVar != null && kubVar.b()) {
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
            if (!(characterStyle instanceof um) && !(characterStyle instanceof vx3)) {
                spannableStringBuilder.removeSpan(characterStyle);
            }
        }
        return spannableStringBuilder;
    }

    public static void release(View view, LongSparseArray<jm> longSparseArray) {
        if (longSparseArray == null) {
            return;
        }
        for (int i = 0; i < longSparseArray.size(); i++) {
            jm valueAt = longSparseArray.valueAt(i);
            if (valueAt != null) {
                valueAt.o(view);
            }
        }
        longSparseArray.clear();
    }

    public static qm update(int i, View view, boolean z, qm qmVar, boolean z2, Layout... layoutArr) {
        int i2;
        um[] umVarArr;
        pm pmVar;
        int i3;
        int i4;
        qm qmVar2 = qmVar;
        Paint.FontMetricsInt fontMetricsInt = null;
        int i5 = 0;
        if (layoutArr != null && layoutArr.length > 0) {
            int i6 = 0;
            while (i6 < layoutArr.length) {
                Layout layout = layoutArr[i6];
                if (layout != null && (layout.getText() instanceof Spanned)) {
                    Spanned spanned = (Spanned) layout.getText();
                    umVarArr = (um[]) spanned.getSpans(i5, spanned.length(), um.class);
                    int i7 = i5;
                    ?? r0 = qmVar2;
                    while (umVarArr != null && i7 < umVarArr.length) {
                        um umVar = umVarArr[i7];
                        if (umVar == null) {
                            i3 = i6;
                        } else {
                            if (z2 && (layout.getText() instanceof Spannable)) {
                                int spanStart = spanned.getSpanStart(umVar);
                                int spanEnd = spanned.getSpanEnd(umVar);
                                Spannable spannable = (Spannable) spanned;
                                spannable.removeSpan(umVar);
                                umVar = cloneSpan(umVar, fontMetricsInt);
                                umVarArr[i7] = umVar;
                                spannable.setSpan(umVar, spanStart, spanEnd, 33);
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
                                    if (((pm) arrayList.get(i8)).d == umVar && ((pm) arrayList.get(i8)).c == layout) {
                                        pmVar = (pm) arrayList.get(i8);
                                        break;
                                    }
                                    i8++;
                                } else {
                                    pmVar = fontMetricsInt;
                                    break;
                                }
                            }
                            if (pmVar == 0) {
                                pm pmVar2 = new pm(view, z);
                                pmVar2.c = layout;
                                if (umVar.standard) {
                                    i4 = 8;
                                } else {
                                    i4 = umVar.cacheType;
                                    if (i4 < 0) {
                                        i4 = i;
                                    }
                                }
                                if (umVar.documentAbsolutePath != null) {
                                    i3 = i6;
                                    pmVar2.f = jm.m(uic.t0, umVar.getDocumentId(), umVar.documentAbsolutePath, i4);
                                } else {
                                    i3 = i6;
                                    TLRPC.Document document = umVar.document;
                                    if (document != null) {
                                        pmVar2.f = jm.l(uic.t0, i4, document);
                                    } else {
                                        long j = umVar.documentId;
                                        if (j != 0) {
                                            pmVar2.f = jm.m(uic.t0, j, null, i4);
                                        }
                                    }
                                }
                                int i9 = umVar.cacheType;
                                if ((i9 == 20 || i9 == 21) && !TextUtils.isEmpty(umVar.emoji)) {
                                    jm jmVar = pmVar2.f;
                                    String str = umVar.emoji;
                                    if (jmVar != null) {
                                        jmVar.q(str);
                                    } else {
                                        pmVar2.h = yx3.g(str);
                                    }
                                }
                                pmVar2.w = h(layout, spanned.getSpanStart(umVar), spanned.getSpanEnd(umVar));
                                pmVar2.e = new Rect();
                                pmVar2.d = umVar;
                                arrayList.add(pmVar2);
                                HashMap hashMap = r0.b;
                                sm smVar = (sm) hashMap.get(layout);
                                if (smVar == null) {
                                    smVar = new sm(pmVar2.a, layout);
                                    hashMap.put(layout, smVar);
                                    r0.c.add(smVar);
                                }
                                smVar.b.add(pmVar2);
                                smVar.a();
                                jm jmVar2 = pmVar2.f;
                                if (jmVar2 != null) {
                                    jmVar2.a(pmVar2);
                                }
                            } else {
                                i3 = i6;
                                pmVar.w = h(layout, spanned.getSpanStart(umVar), spanned.getSpanEnd(umVar));
                            }
                        }
                        i7++;
                        i6 = i3;
                        fontMetricsInt = null;
                        i5 = 0;
                        r0 = r0;
                    }
                    i2 = i6;
                    qmVar2 = r0;
                } else {
                    i2 = i6;
                    umVarArr = null;
                    qmVar2 = qmVar2;
                }
                if (qmVar2 != null) {
                    ArrayList arrayList2 = qmVar2.a;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        if (((pm) arrayList2.get(i10)).c == layout) {
                            um umVar2 = ((pm) arrayList2.get(i10)).d;
                            for (int i11 = 0; umVarArr != null && i11 < umVarArr.length; i11++) {
                                if (umVarArr[i11] != umVar2) {
                                }
                            }
                            qmVar2.b(i10);
                            i10--;
                        }
                        i10++;
                    }
                }
                i6 = i2 + 1;
                fontMetricsInt = null;
                i5 = 0;
            }
            if (qmVar2 != null) {
                ArrayList arrayList3 = qmVar2.a;
                int i12 = 0;
                while (i12 < arrayList3.size()) {
                    Layout layout2 = ((pm) arrayList3.get(i12)).c;
                    int i13 = 0;
                    while (true) {
                        if (i13 < layoutArr.length) {
                            if (layoutArr[i13] != layout2) {
                                i13++;
                            }
                        } else {
                            qmVar2.b(i12);
                            i12--;
                            break;
                        }
                    }
                    i12++;
                }
            }
            return qmVar2;
        } else if (qmVar2 != null) {
            ArrayList arrayList4 = qmVar2.a;
            arrayList4.clear();
            while (arrayList4.size() > 0) {
                qmVar2.b(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.um.draw(android.graphics.Canvas, java.lang.CharSequence, int, int, float, int, int, int, android.graphics.Paint):void");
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
                public final um b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    um umVar = this.b;
                    switch (b) {
                        case 0:
                            umVar.i(valueAnimator2);
                            return;
                        default:
                            umVar.j(valueAnimator2);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new om(this, (byte) 0));
            this.scaleAnimator.setDuration(130L);
            this.scaleAnimator.setInterpolator(n63.f);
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
                public final um b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    um umVar = this.b;
                    switch (b) {
                        case 0:
                            umVar.i(valueAnimator22);
                            return;
                        default:
                            umVar.j(valueAnimator22);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new om(this, (byte) 1));
            this.scaleAnimator.setInterpolator(n63.f);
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
            int M = ul.M(8.0f);
            int M2 = ul.M(10.0f);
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
        this.scale = ul.T1(0.2f, 1.0f, floatValue);
        lockPositionChanging = false;
    }

    public final void j(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.extraScale = floatValue;
        this.scale = ul.T1(0.0f, 1.0f, floatValue);
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(this.fontMetrics.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = ul.M(20.0f);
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

    public um setMinimumLineHeight(int i) {
        this.minimumLineHeight = i;
        return this;
    }

    public um setPreserveFontMetrics(boolean z) {
        this.preserveFontMetrics = z;
        return this;
    }

    public void setRemoved(Runnable runnable) {
        this.removedAction = runnable;
        this.isRemoved = true;
        this.extraScale = 1.0f;
    }

    public um setSize(int i) {
        this.size = i;
        return this;
    }

    public void applyFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
    }

    public static void release(View view, qm qmVar) {
        if (qmVar != null) {
            while (qmVar.a.size() > 0) {
                qmVar.b(0);
            }
        }
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt, int i, int i2) {
        this.fontMetrics = fontMetricsInt;
        this.size = i;
        this.cacheType = i2;
    }

    public um(TLRPC.Document document, float f, Paint.FontMetricsInt fontMetricsInt) {
        this(document.id, f, fontMetricsInt);
        this.document = document;
    }

    public um(long j, Paint.FontMetricsInt fontMetricsInt) {
        this(j, 1.2f, fontMetricsInt);
    }

    public um(TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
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

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, qm qmVar, float f, List<axa> list, float f2, float f3, float f4, float f5) {
        drawAnimatedEmojis(canvas, layout, qmVar, f, list, f2, f3, f4, f5, null);
    }

    public static qm update(int i, View view, qm qmVar, ArrayList<h97> arrayList, boolean z) {
        return update(i, view, false, qmVar, arrayList, z);
    }

    public static qm update(int i, View view, boolean z, qm qmVar, ArrayList<h97> arrayList) {
        return update(i, view, z, qmVar, arrayList, false);
    }

    public static qm update(int i, View view, boolean z, qm qmVar, ArrayList<h97> arrayList, boolean z2) {
        Layout[] layoutArr = new Layout[arrayList == null ? 0 : arrayList.size()];
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                layoutArr[i2] = arrayList.get(i2).e;
            }
        }
        return update(i, view, z, qmVar, z2, layoutArr);
    }

    public static qm update(int i, View view, qm qmVar, Layout... layoutArr) {
        return update(i, view, false, qmVar, layoutArr);
    }

    public static qm update(int i, View view, boolean z, qm qmVar, Layout... layoutArr) {
        return update(i, view, z, qmVar, false, layoutArr);
    }

    public static qm update(int i, View view, qm qmVar, ArrayList<h97> arrayList) {
        return update(i, view, qmVar, arrayList, false);
    }

    public static LongSparseArray<jm> update(View view, um[] umVarArr, LongSparseArray<jm> longSparseArray) {
        return update(0, view, umVarArr, longSparseArray);
    }

    public static LongSparseArray<jm> update(int i, View view, um[] umVarArr, LongSparseArray<jm> longSparseArray) {
        int i2;
        jm m;
        int i3;
        if (umVarArr == null) {
            return longSparseArray;
        }
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray<>();
        }
        int i4 = 0;
        while (i4 < longSparseArray.size()) {
            long keyAt = longSparseArray.keyAt(i4);
            jm jmVar = longSparseArray.get(keyAt);
            if (jmVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (um umVar : umVarArr) {
                    i3 = (umVar == null || umVar.getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                jmVar.o(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (um umVar2 : umVarArr) {
            if (umVar2 != null && longSparseArray.get(umVar2.getDocumentId()) == null) {
                if (umVar2.standard) {
                    i2 = 8;
                } else {
                    i2 = umVar2.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                TLRPC.Document document = umVar2.document;
                int i5 = uic.t0;
                if (document != null) {
                    m = jm.l(i5, i2, document);
                } else {
                    m = jm.m(i5, umVar2.documentId, null, i2);
                }
                m.b(view);
                longSparseArray.put(umVar2.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }

    public static LongSparseArray<jm> update(View view, ArrayList<um> arrayList, LongSparseArray<jm> longSparseArray) {
        return update(0, view, arrayList, longSparseArray);
    }

    public static LongSparseArray<jm> update(int i, View view, ArrayList<um> arrayList, LongSparseArray<jm> longSparseArray) {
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
            jm jmVar = longSparseArray.get(keyAt);
            if (jmVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (i3 = 0; i3 < arrayList.size(); i3 = i3 + 1) {
                    i3 = (arrayList.get(i3) == null || arrayList.get(i3).getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                jmVar.b(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            um umVar = arrayList.get(i5);
            if (umVar != null && longSparseArray.get(umVar.getDocumentId()) == null) {
                if (umVar.standard) {
                    i2 = 8;
                } else {
                    i2 = umVar.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                jm m = jm.m(uic.t0, umVar.documentId, null, i2);
                m.b(view);
                longSparseArray.put(umVar.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }
}
