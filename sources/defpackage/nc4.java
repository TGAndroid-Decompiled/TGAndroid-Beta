package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Stack;
public final class nc4 extends na6 {
    public final stb M;
    public lc4 N;
    public int O;
    public ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public final Stack S;
    public boolean T;
    public boolean U;
    private final Path V;
    public Layout W;
    public SpannableStringBuilder a0;
    public int b0;
    public final Paint c0;
    private final Path d0;
    public final float[] e0;
    public Drawable f0;
    public int g0;
    public byte h0;
    public kc4 i0;
    public fec j0;
    public float k0;
    public float l0;
    public boolean m0;

    public nc4(Context context, stb stbVar) {
        super(context, stbVar);
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.S = new Stack();
        this.V = new Path();
        this.c0 = new Paint(1);
        this.d0 = new Path();
        this.e0 = new float[8];
        this.h0 = (byte) 0;
        this.M = stbVar;
    }

    public final void e(SpannableStringBuilder spannableStringBuilder) {
        jc4[] jc4VarArr;
        setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (getText() instanceof Spannable) {
            Spannable spannable = (Spannable) getText();
            for (jc4 jc4Var : (jc4[]) spannable.getSpans(0, spannable.length(), jc4.class)) {
                if (!TextUtils.isEmpty(jc4Var.a.a)) {
                    try {
                        cm2.c(spannable, spannable.getSpanStart(jc4Var), spannable.getSpanEnd(jc4Var), jc4Var.a.a);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public final void f() {
        this.m0 = false;
        this.h0 = (byte) 0;
        this.j0 = null;
        if (this.i0 != null) {
            this.i0 = null;
            invalidate();
        }
    }

    public final void g() {
        nc4 nc4Var;
        ArrayList arrayList = this.R;
        if (arrayList == null) {
            return;
        }
        Stack stack = this.S;
        stack.addAll(arrayList);
        arrayList.clear();
        if (!this.T && getLayout() != null && (getText() instanceof Spanned)) {
            ArrayList arrayList2 = this.P;
            short s = fva.A;
            int measuredWidth = getMeasuredWidth();
            Layout layout = getLayout();
            if (measuredWidth <= 0) {
                measuredWidth = -2;
            }
            int i = measuredWidth;
            nc4Var = this;
            fva.a(nc4Var, layout, 0, i, (Spanned) getText(), stack, arrayList, arrayList2);
        } else {
            nc4Var = this;
        }
        nc4Var.invalidate();
    }

    public final boolean h(SpannableStringBuilder spannableStringBuilder, Class cls, int i) {
        Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cls);
        if (spans.length != 0 && i > 0) {
            StaticLayout build = StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), getPaint(), i).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(getLineSpacingExtra(), getLineSpacingMultiplier()).setIncludePad(getIncludeFontPadding()).setBreakStrategy(getBreakStrategy()).setHyphenationFrequency(getHyphenationFrequency()).build();
            ArrayList arrayList = new ArrayList();
            for (Object obj : spans) {
                int spanStart = spannableStringBuilder.getSpanStart(obj);
                int spanEnd = spannableStringBuilder.getSpanEnd(obj);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    int lineForOffset = build.getLineForOffset(spanEnd - 1);
                    for (int lineForOffset2 = build.getLineForOffset(spanStart); lineForOffset2 < lineForOffset; lineForOffset2++) {
                        int lineEnd = build.getLineEnd(lineForOffset2);
                        if (lineEnd > spanStart && lineEnd < spanEnd && spannableStringBuilder.charAt(lineEnd - 1) != '\n') {
                            arrayList.add(Integer.valueOf(lineEnd));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                Collections.sort(arrayList);
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    spannableStringBuilder.insert(((Integer) arrayList.get(size)).intValue(), "\n");
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        ArrayList arrayList;
        float f;
        boolean z2;
        b79[] b79VarArr;
        int i;
        float f2;
        float f3;
        int i2;
        float f4;
        float[] fArr;
        jc4[] jc4VarArr;
        Canvas canvas2 = canvas;
        Layout layout = getLayout();
        Layout layout2 = this.W;
        ArrayList arrayList2 = this.Q;
        if (layout != layout2) {
            this.W = layout;
            this.P = b79.g(layout, this.P);
            arrayList2.clear();
            if (layout != null && (layout.getText() instanceof Spanned)) {
                Spanned spanned = (Spanned) layout.getText();
                for (jc4 jc4Var : (jc4[]) spanned.getSpans(0, spanned.length(), jc4.class)) {
                    int spanStart = spanned.getSpanStart(jc4Var);
                    int spanEnd = spanned.getSpanEnd(jc4Var);
                    if (spanStart >= 0 && spanEnd > spanStart) {
                        ?? obj = new Object();
                        obj.a = jc4Var;
                        int lineForOffset = layout.getLineForOffset(spanStart);
                        int lineForOffset2 = layout.getLineForOffset(Math.max(spanStart, spanEnd - 1));
                        obj.b = jc4Var.c() + layout.getLineTop(lineForOffset);
                        jc4Var.d.w = Math.max(0, (layout.getLineBottom(lineForOffset2) - jc4Var.b()) - obj.b);
                        arrayList2.add(obj);
                    }
                }
            }
            g();
        }
        float totalPaddingLeft = getTotalPaddingLeft() - getScrollX();
        float totalPaddingTop = getTotalPaddingTop() - getScrollY();
        Layout layout3 = getLayout();
        if (layout3 != null && (((arrayList = this.P) != null && !arrayList.isEmpty()) || !arrayList2.isEmpty())) {
            canvas2.save();
            canvas2.translate(totalPaddingLeft, totalPaddingTop);
            boolean z3 = layout3.getText() instanceof Spanned;
            stb stbVar = this.M;
            if (z3) {
                Spanned spanned2 = (Spanned) layout3.getText();
                b79[] b79VarArr2 = (b79[]) spanned2.getSpans(0, spanned2.length(), b79.class);
                if (b79VarArr2.length != 0) {
                    int i3 = this.O;
                    if (i3 == 0) {
                        i3 = xtb.v0(xtb.Ld, stbVar);
                    }
                    Drawable drawable = this.f0;
                    if (drawable == null) {
                        drawable = getContext().getResources().getDrawable(2131231973).mutate();
                        this.f0 = drawable;
                    }
                    if (this.g0 != i3) {
                        this.g0 = i3;
                        drawable.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
                    }
                    float width = layout3.getWidth();
                    float M = ol.M(5.0f);
                    int length = b79VarArr2.length;
                    int i4 = 0;
                    while (i4 < length) {
                        b79 b79Var = b79VarArr2[i4];
                        int spanStart2 = spanned2.getSpanStart(b79Var);
                        int spanEnd2 = spanned2.getSpanEnd(b79Var);
                        if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                            b79VarArr = b79VarArr2;
                            int lineForOffset3 = layout3.getLineForOffset(spanStart2);
                            int lineForOffset4 = layout3.getLineForOffset(Math.max(spanStart2, spanEnd2 - 1));
                            float M2 = ol.M(4.0f) + layout3.getLineTop(lineForOffset3);
                            float lineBottom = layout3.getLineBottom(lineForOffset4) - ol.M(4.0f);
                            f3 = M;
                            ol.P.set(0.0f, M2, width, lineBottom);
                            int i5 = 0;
                            while (true) {
                                f4 = M2;
                                fArr = this.e0;
                                if (i5 >= 8) {
                                    break;
                                }
                                fArr[i5] = f3;
                                i5++;
                                M2 = f4;
                            }
                            this.d0.rewind();
                            Path path = this.d0;
                            RectF rectF = ol.P;
                            f2 = width;
                            path.addRoundRect(rectF, fArr, Path.Direction.CW);
                            canvas2.save();
                            canvas2.clipPath(this.d0);
                            int p1 = xtb.p1(0.1f, i3);
                            int i6 = length;
                            Paint paint = this.c0;
                            paint.setColor(p1);
                            canvas2.drawRect(rectF, paint);
                            paint.setColor(i3);
                            i2 = i6;
                            canvas2.drawRect(0.0f, f4, ol.M(3.0f), lineBottom, paint);
                            canvas2.restore();
                            i = i3;
                            this.f0.setBounds((int) ((f2 - ol.M(4.0f)) - this.f0.getIntrinsicWidth()), (int) (ol.M(4.0f) + f4), (int) (f2 - ol.M(4.0f)), (int) (f4 + ol.M(4.0f) + this.f0.getIntrinsicHeight()));
                            this.f0.draw(canvas2);
                        } else {
                            b79VarArr = b79VarArr2;
                            i = i3;
                            f2 = width;
                            f3 = M;
                            i2 = length;
                        }
                        i4++;
                        length = i2;
                        b79VarArr2 = b79VarArr;
                        M = f3;
                        width = f2;
                        i3 = i;
                    }
                }
            }
            int v0 = xtb.v0(xtb.ol, stbVar);
            int p12 = xtb.p1(0.5f, xtb.v0(xtb.Vc, stbVar));
            int size = arrayList2.size();
            int i7 = 0;
            while (i7 < size) {
                int i8 = i7 + 1;
                kc4 kc4Var = (kc4) arrayList2.get(i7);
                canvas2.save();
                canvas2.translate(0.0f, kc4Var.b);
                q87 q87Var = kc4Var.a.d;
                float width2 = layout3.getWidth();
                if (this.i0 == kc4Var) {
                    f = width2;
                    z2 = true;
                } else {
                    f = width2;
                    z2 = false;
                }
                Canvas canvas3 = canvas2;
                q87Var.k(canvas3, f, v0, p12, z2, 1.0f);
                canvas2 = canvas3;
                canvas2.restore();
                i7 = i8;
            }
            canvas2.restore();
        }
        ArrayList arrayList3 = this.R;
        if (arrayList3.isEmpty()) {
            super.onDraw(canvas);
            return;
        }
        canvas2.save();
        this.V.rewind();
        int size2 = arrayList3.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj2 = arrayList3.get(i9);
            i9++;
            Rect bounds = ((fva) obj2).getBounds();
            this.V.addRect(bounds.left + totalPaddingLeft, bounds.top + totalPaddingTop, bounds.right + totalPaddingLeft, bounds.bottom + totalPaddingTop, Path.Direction.CW);
        }
        canvas2.clipPath(this.V, Region.Op.DIFFERENCE);
        super.onDraw(canvas);
        canvas2.restore();
        if (((fva) arrayList3.get(0)).f()) {
            canvas2.save();
            canvas2.clipPath(this.V);
            this.V.rewind();
            ((fva) arrayList3.get(0)).e(this.V);
            canvas2.clipPath(this.V);
            super.onDraw(canvas);
            canvas2.restore();
        }
        if (((fva) arrayList3.get(0)).n != -1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas2.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), null, 31);
        } else {
            canvas2.save();
        }
        canvas2.translate(totalPaddingLeft, totalPaddingTop + ol.M(2.0f));
        int size3 = arrayList3.size();
        int i10 = 0;
        while (i10 < size3) {
            Object obj3 = arrayList3.get(i10);
            i10++;
            fva fvaVar = (fva) obj3;
            fvaVar.i(getPaint().getColor());
            fvaVar.draw(canvas2);
        }
        if (z) {
            this.V.rewind();
            ((fva) arrayList3.get(0)).e(this.V);
            canvas2.drawPath(this.V, xtb.Gm);
        }
        canvas2.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getCompoundPaddingLeft()) - getCompoundPaddingRight();
        if (this.a0 != null && size > 0 && size != this.b0) {
            this.b0 = size;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.a0);
            if ((h(spannableStringBuilder, b79.class, size - ol.M(26.0f)) | h(spannableStringBuilder, jc4.class, size - ol.M(14.0f))) || getText() == null || getText().length() != this.a0.length()) {
                e(spannableStringBuilder);
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.W = null;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.W = null;
        invalidate();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc4.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAccentColor(int i) {
        if (this.O != i) {
            this.O = i;
            invalidate();
        }
    }

    public void setMonoCopier(lc4 lc4Var) {
        this.N = lc4Var;
    }
}
