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
public class pm extends ReplacementSpan {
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

    public pm(long j, float f, Paint.FontMetricsInt fontMetricsInt) {
        this.extraScale = 1.0f;
        this.full = false;
        this.top = false;
        this.invert = false;
        this.size = pl.M(20.0f);
        this.cacheType = -1;
        this.recordPositions = true;
        this.documentId = j;
        this.scale = f;
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(fontMetricsInt.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = pl.M(20.0f);
            }
        }
    }

    public static void applyFontMetricsForString(CharSequence charSequence, Paint paint) {
        if (charSequence instanceof Spannable) {
            pm[] pmVarArr = (pm[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), pm.class);
            if (pmVarArr != null) {
                for (pm pmVar : pmVarArr) {
                    pmVar.applyFontMetrics(paint.getFontMetricsInt());
                }
            }
        }
    }

    public static pm cloneSpan(pm pmVar, Paint.FontMetricsInt fontMetricsInt) {
        pm pmVar2;
        Paint.FontMetricsInt fontMetricsInt2;
        Paint.FontMetricsInt fontMetricsInt3;
        TLRPC.Document document = pmVar.document;
        if (document != null) {
            float f = pmVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt3 = fontMetricsInt;
            } else {
                fontMetricsInt3 = pmVar.fontMetrics;
            }
            pmVar2 = new pm(document, f, fontMetricsInt3);
        } else {
            long j = pmVar.documentId;
            float f2 = pmVar.scale;
            if (fontMetricsInt != null) {
                fontMetricsInt2 = fontMetricsInt;
            } else {
                fontMetricsInt2 = pmVar.fontMetrics;
            }
            pmVar2 = new pm(j, f2, fontMetricsInt2);
        }
        if (fontMetricsInt != null) {
            pmVar2.size = pmVar.size;
        }
        pmVar2.fromEmojiKeyboard = pmVar.fromEmojiKeyboard;
        pmVar2.isAdded = pmVar.isAdded;
        pmVar2.isRemoved = pmVar.isRemoved;
        return pmVar2;
    }

    public static CharSequence cloneSpans(CharSequence charSequence, int i, Paint.FontMetricsInt fontMetricsInt, float f) {
        pm[] pmVarArr;
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, spanned.length(), CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0 && ((pmVarArr = (pm[]) spanned.getSpans(0, spanned.length(), pm.class)) == null || pmVarArr.length > 0)) {
            charSequence = new SpannableString(spanned);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                CharacterStyle characterStyle = characterStyleArr[i2];
                if (characterStyle != null && (characterStyle instanceof pm)) {
                    int spanStart = spanned.getSpanStart(characterStyle);
                    int spanEnd = spanned.getSpanEnd(characterStyleArr[i2]);
                    pm pmVar = (pm) characterStyleArr[i2];
                    charSequence.removeSpan(pmVar);
                    pm cloneSpan = cloneSpan(pmVar, fontMetricsInt);
                    if (i != -1) {
                        cloneSpan.cacheType = i;
                    }
                    cloneSpan.scale = pmVar.scale * f;
                    charSequence.setSpan(cloneSpan, spanStart, spanEnd, 33);
                }
            }
        }
        return charSequence;
    }

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, lm lmVar, float f, List<swa> list, float f2, float f3, float f4, float f5, ColorFilter colorFilter) {
        boolean z;
        float f6;
        float f7;
        ColorFilter colorFilter2;
        if (canvas != null && layout != null && lmVar != null) {
            ArrayList arrayList = lmVar.c;
            boolean z2 = false;
            if (ux3.m == 0.0f && f == 0.0f) {
                z = false;
            } else {
                canvas.save();
                canvas.translate(0.0f, ux3.m + pl.M(20.0f * f));
                z = true;
            }
            long currentTimeMillis = System.currentTimeMillis();
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                nm nmVar = (nm) arrayList.get(i);
                if (nmVar.a == layout) {
                    ArrayList arrayList2 = nmVar.b;
                    int i2 = z2 ? 1 : 0;
                    ?? r8 = z2;
                    while (i2 < arrayList2.size()) {
                        km kmVar = (km) arrayList2.get(i2);
                        if (kmVar != null) {
                            em emVar = kmVar.f;
                            if (emVar != null) {
                                emVar.setColorFilter(colorFilter);
                            }
                            pm pmVar = kmVar.d;
                            if (pmVar.spanDrawn) {
                                float f8 = pmVar.measuredSize / 2.0f;
                                float f9 = pmVar.lastDrawnCx;
                                float f10 = pmVar.lastDrawnCy;
                                kmVar.e.set((int) (f9 - f8), (int) (f10 - f8), (int) (f9 + f8), (int) (f10 + f8));
                                if (list != null && !list.isEmpty() && kmVar.w) {
                                    f6 = 0.0f;
                                    f7 = Math.max(0.0f, list.get(r8).n);
                                } else {
                                    f6 = 0.0f;
                                    f7 = 1.0f;
                                }
                                kmVar.r = f4;
                                kmVar.s = f7;
                                if (f2 != f6 || f3 != f6) {
                                    Rect rect = kmVar.e;
                                    if (rect.bottom < f2 || rect.top > f3) {
                                        kmVar.n = true;
                                    }
                                }
                                kmVar.n = r8;
                                em emVar2 = kmVar.f;
                                int i3 = -1;
                                if (emVar2 == null) {
                                    if (kmVar.h != null) {
                                        float extraScale = kmVar.d.getExtraScale();
                                        kmVar.h.setAlpha((int) (kmVar.s * 255.0f * f5));
                                        kmVar.h.setBounds(kmVar.e);
                                        if (extraScale == 1.0f && !kmVar.d.invert) {
                                            kmVar.h.draw(canvas);
                                        } else {
                                            canvas.save();
                                            if (!kmVar.d.invert) {
                                                i3 = 1;
                                            }
                                            canvas.scale(i3 * extraScale, extraScale, kmVar.e.centerX(), kmVar.e.centerY());
                                            kmVar.h.draw(canvas);
                                            canvas.restore();
                                        }
                                    }
                                } else if (emVar2.k != null) {
                                    if (colorFilter == null) {
                                        colorFilter2 = lvb.v3;
                                    } else {
                                        colorFilter2 = colorFilter;
                                    }
                                    emVar2.setColorFilter(colorFilter2);
                                    kmVar.f.p(currentTimeMillis);
                                    float extraScale2 = kmVar.d.getExtraScale();
                                    if (extraScale2 == 1.0f && !kmVar.d.invert) {
                                        em emVar3 = kmVar.f;
                                        Rect rect2 = kmVar.e;
                                        float f11 = kmVar.s * f5;
                                        vl vlVar = emVar3.k;
                                        if (vlVar != null) {
                                            vlVar.j0(rect2);
                                            emVar3.k.setAlpha(f11);
                                            emVar3.k.h(canvas, null);
                                        }
                                    } else {
                                        canvas.save();
                                        if (!kmVar.d.invert) {
                                            i3 = 1;
                                        }
                                        canvas.scale(i3 * extraScale2, extraScale2, kmVar.e.centerX(), kmVar.e.centerY());
                                        em emVar4 = kmVar.f;
                                        Rect rect3 = kmVar.e;
                                        float f12 = kmVar.s * f5;
                                        vl vlVar2 = emVar4.k;
                                        if (vlVar2 != null) {
                                            vlVar2.j0(rect3);
                                            emVar4.k.setAlpha(f12);
                                            emVar4.k.h(canvas, null);
                                        }
                                        canvas.restore();
                                    }
                                    if (kmVar.d.g()) {
                                        kmVar.invalidate();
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
            dub[] dubVarArr = (dub[]) ((Spanned) layout.getText()).getSpans(Math.max(0, i), Math.min(layout.getText().length() - 1, i2), dub.class);
            for (int i3 = 0; dubVarArr != null && i3 < dubVarArr.length; i3++) {
                dub dubVar = dubVarArr[i3];
                if (dubVar != null && dubVar.b()) {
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
            if (!(characterStyle instanceof pm) && !(characterStyle instanceof rx3)) {
                spannableStringBuilder.removeSpan(characterStyle);
            }
        }
        return spannableStringBuilder;
    }

    public static void release(View view, LongSparseArray<em> longSparseArray) {
        if (longSparseArray == null) {
            return;
        }
        for (int i = 0; i < longSparseArray.size(); i++) {
            em valueAt = longSparseArray.valueAt(i);
            if (valueAt != null) {
                valueAt.o(view);
            }
        }
        longSparseArray.clear();
    }

    public static lm update(int i, View view, boolean z, lm lmVar, boolean z2, Layout... layoutArr) {
        int i2;
        pm[] pmVarArr;
        km kmVar;
        int i3;
        int i4;
        lm lmVar2 = lmVar;
        Paint.FontMetricsInt fontMetricsInt = null;
        int i5 = 0;
        if (layoutArr != null && layoutArr.length > 0) {
            int i6 = 0;
            while (i6 < layoutArr.length) {
                Layout layout = layoutArr[i6];
                if (layout != null && (layout.getText() instanceof Spanned)) {
                    Spanned spanned = (Spanned) layout.getText();
                    pmVarArr = (pm[]) spanned.getSpans(i5, spanned.length(), pm.class);
                    int i7 = i5;
                    ?? r0 = lmVar2;
                    while (pmVarArr != null && i7 < pmVarArr.length) {
                        pm pmVar = pmVarArr[i7];
                        if (pmVar == null) {
                            i3 = i6;
                        } else {
                            if (z2 && (layout.getText() instanceof Spannable)) {
                                int spanStart = spanned.getSpanStart(pmVar);
                                int spanEnd = spanned.getSpanEnd(pmVar);
                                Spannable spannable = (Spannable) spanned;
                                spannable.removeSpan(pmVar);
                                pmVar = cloneSpan(pmVar, fontMetricsInt);
                                pmVarArr[i7] = pmVar;
                                spannable.setSpan(pmVar, spanStart, spanEnd, 33);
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
                                    if (((km) arrayList.get(i8)).d == pmVar && ((km) arrayList.get(i8)).c == layout) {
                                        kmVar = (km) arrayList.get(i8);
                                        break;
                                    }
                                    i8++;
                                } else {
                                    kmVar = fontMetricsInt;
                                    break;
                                }
                            }
                            if (kmVar == 0) {
                                km kmVar2 = new km(view, z);
                                kmVar2.c = layout;
                                if (pmVar.standard) {
                                    i4 = 8;
                                } else {
                                    i4 = pmVar.cacheType;
                                    if (i4 < 0) {
                                        i4 = i;
                                    }
                                }
                                if (pmVar.documentAbsolutePath != null) {
                                    i3 = i6;
                                    kmVar2.f = em.m(nic.t0, pmVar.getDocumentId(), pmVar.documentAbsolutePath, i4);
                                } else {
                                    i3 = i6;
                                    TLRPC.Document document = pmVar.document;
                                    if (document != null) {
                                        kmVar2.f = em.l(nic.t0, i4, document);
                                    } else {
                                        long j = pmVar.documentId;
                                        if (j != 0) {
                                            kmVar2.f = em.m(nic.t0, j, null, i4);
                                        }
                                    }
                                }
                                int i9 = pmVar.cacheType;
                                if ((i9 == 20 || i9 == 21) && !TextUtils.isEmpty(pmVar.emoji)) {
                                    em emVar = kmVar2.f;
                                    String str = pmVar.emoji;
                                    if (emVar != null) {
                                        emVar.q(str);
                                    } else {
                                        kmVar2.h = ux3.g(str);
                                    }
                                }
                                kmVar2.w = h(layout, spanned.getSpanStart(pmVar), spanned.getSpanEnd(pmVar));
                                kmVar2.e = new Rect();
                                kmVar2.d = pmVar;
                                arrayList.add(kmVar2);
                                HashMap hashMap = r0.b;
                                nm nmVar = (nm) hashMap.get(layout);
                                if (nmVar == null) {
                                    nmVar = new nm(kmVar2.a, layout);
                                    hashMap.put(layout, nmVar);
                                    r0.c.add(nmVar);
                                }
                                nmVar.b.add(kmVar2);
                                nmVar.a();
                                em emVar2 = kmVar2.f;
                                if (emVar2 != null) {
                                    emVar2.a(kmVar2);
                                }
                            } else {
                                i3 = i6;
                                kmVar.w = h(layout, spanned.getSpanStart(pmVar), spanned.getSpanEnd(pmVar));
                            }
                        }
                        i7++;
                        i6 = i3;
                        fontMetricsInt = null;
                        i5 = 0;
                        r0 = r0;
                    }
                    i2 = i6;
                    lmVar2 = r0;
                } else {
                    i2 = i6;
                    pmVarArr = null;
                    lmVar2 = lmVar2;
                }
                if (lmVar2 != null) {
                    ArrayList arrayList2 = lmVar2.a;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        if (((km) arrayList2.get(i10)).c == layout) {
                            pm pmVar2 = ((km) arrayList2.get(i10)).d;
                            for (int i11 = 0; pmVarArr != null && i11 < pmVarArr.length; i11++) {
                                if (pmVarArr[i11] != pmVar2) {
                                }
                            }
                            lmVar2.b(i10);
                            i10--;
                        }
                        i10++;
                    }
                }
                i6 = i2 + 1;
                fontMetricsInt = null;
                i5 = 0;
            }
            if (lmVar2 != null) {
                ArrayList arrayList3 = lmVar2.a;
                int i12 = 0;
                while (i12 < arrayList3.size()) {
                    Layout layout2 = ((km) arrayList3.get(i12)).c;
                    int i13 = 0;
                    while (true) {
                        if (i13 < layoutArr.length) {
                            if (layoutArr[i13] != layout2) {
                                i13++;
                            }
                        } else {
                            lmVar2.b(i12);
                            i12--;
                            break;
                        }
                    }
                    i12++;
                }
            }
            return lmVar2;
        } else if (lmVar2 != null) {
            ArrayList arrayList4 = lmVar2.a;
            arrayList4.clear();
            while (arrayList4.size() > 0) {
                lmVar2.b(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm.draw(android.graphics.Canvas, java.lang.CharSequence, int, int, float, int, int, int, android.graphics.Paint):void");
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
                public final pm b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    pm pmVar = this.b;
                    switch (b) {
                        case 0:
                            pmVar.i(valueAnimator2);
                            return;
                        default:
                            pmVar.j(valueAnimator2);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new jm(this, (byte) 0));
            this.scaleAnimator.setDuration(130L);
            this.scaleAnimator.setInterpolator(j63.f);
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
                public final pm b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    pm pmVar = this.b;
                    switch (b) {
                        case 0:
                            pmVar.i(valueAnimator22);
                            return;
                        default:
                            pmVar.j(valueAnimator22);
                            return;
                    }
                }
            });
            this.scaleAnimator.addListener(new jm(this, (byte) 1));
            this.scaleAnimator.setInterpolator(j63.f);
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
            int M = pl.M(8.0f);
            int M2 = pl.M(10.0f);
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
        this.scale = pl.T1(0.2f, 1.0f, floatValue);
        lockPositionChanging = false;
    }

    public final void j(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.extraScale = floatValue;
        this.scale = pl.T1(0.0f, 1.0f, floatValue);
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(this.fontMetrics.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = pl.M(20.0f);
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

    public pm setMinimumLineHeight(int i) {
        this.minimumLineHeight = i;
        return this;
    }

    public pm setPreserveFontMetrics(boolean z) {
        this.preserveFontMetrics = z;
        return this;
    }

    public void setRemoved(Runnable runnable) {
        this.removedAction = runnable;
        this.isRemoved = true;
        this.extraScale = 1.0f;
    }

    public pm setSize(int i) {
        this.size = i;
        return this;
    }

    public void applyFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
    }

    public static void release(View view, lm lmVar) {
        if (lmVar != null) {
            while (lmVar.a.size() > 0) {
                lmVar.b(0);
            }
        }
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt, int i, int i2) {
        this.fontMetrics = fontMetricsInt;
        this.size = i;
        this.cacheType = i2;
    }

    public pm(TLRPC.Document document, float f, Paint.FontMetricsInt fontMetricsInt) {
        this(document.id, f, fontMetricsInt);
        this.document = document;
    }

    public pm(long j, Paint.FontMetricsInt fontMetricsInt) {
        this(j, 1.2f, fontMetricsInt);
    }

    public pm(TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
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

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, lm lmVar, float f, List<swa> list, float f2, float f3, float f4, float f5) {
        drawAnimatedEmojis(canvas, layout, lmVar, f, list, f2, f3, f4, f5, null);
    }

    public static lm update(int i, View view, lm lmVar, ArrayList<b97> arrayList, boolean z) {
        return update(i, view, false, lmVar, arrayList, z);
    }

    public static lm update(int i, View view, boolean z, lm lmVar, ArrayList<b97> arrayList) {
        return update(i, view, z, lmVar, arrayList, false);
    }

    public static lm update(int i, View view, boolean z, lm lmVar, ArrayList<b97> arrayList, boolean z2) {
        Layout[] layoutArr = new Layout[arrayList == null ? 0 : arrayList.size()];
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                layoutArr[i2] = arrayList.get(i2).e;
            }
        }
        return update(i, view, z, lmVar, z2, layoutArr);
    }

    public static lm update(int i, View view, lm lmVar, Layout... layoutArr) {
        return update(i, view, false, lmVar, layoutArr);
    }

    public static lm update(int i, View view, boolean z, lm lmVar, Layout... layoutArr) {
        return update(i, view, z, lmVar, false, layoutArr);
    }

    public static lm update(int i, View view, lm lmVar, ArrayList<b97> arrayList) {
        return update(i, view, lmVar, arrayList, false);
    }

    public static LongSparseArray<em> update(View view, pm[] pmVarArr, LongSparseArray<em> longSparseArray) {
        return update(0, view, pmVarArr, longSparseArray);
    }

    public static LongSparseArray<em> update(int i, View view, pm[] pmVarArr, LongSparseArray<em> longSparseArray) {
        int i2;
        em m;
        int i3;
        if (pmVarArr == null) {
            return longSparseArray;
        }
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray<>();
        }
        int i4 = 0;
        while (i4 < longSparseArray.size()) {
            long keyAt = longSparseArray.keyAt(i4);
            em emVar = longSparseArray.get(keyAt);
            if (emVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (pm pmVar : pmVarArr) {
                    i3 = (pmVar == null || pmVar.getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                emVar.o(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (pm pmVar2 : pmVarArr) {
            if (pmVar2 != null && longSparseArray.get(pmVar2.getDocumentId()) == null) {
                if (pmVar2.standard) {
                    i2 = 8;
                } else {
                    i2 = pmVar2.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                TLRPC.Document document = pmVar2.document;
                int i5 = nic.t0;
                if (document != null) {
                    m = em.l(i5, i2, document);
                } else {
                    m = em.m(i5, pmVar2.documentId, null, i2);
                }
                m.b(view);
                longSparseArray.put(pmVar2.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }

    public static LongSparseArray<em> update(View view, ArrayList<pm> arrayList, LongSparseArray<em> longSparseArray) {
        return update(0, view, arrayList, longSparseArray);
    }

    public static LongSparseArray<em> update(int i, View view, ArrayList<pm> arrayList, LongSparseArray<em> longSparseArray) {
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
            em emVar = longSparseArray.get(keyAt);
            if (emVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (i3 = 0; i3 < arrayList.size(); i3 = i3 + 1) {
                    i3 = (arrayList.get(i3) == null || arrayList.get(i3).getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                emVar.b(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            pm pmVar = arrayList.get(i5);
            if (pmVar != null && longSparseArray.get(pmVar.getDocumentId()) == null) {
                if (pmVar.standard) {
                    i2 = 8;
                } else {
                    i2 = pmVar.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                em m = em.m(nic.t0, pmVar.documentId, null, i2);
                m.b(view);
                longSparseArray.put(pmVar.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }
}
