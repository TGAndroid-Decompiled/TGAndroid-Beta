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
public final class ah4 extends mi6 {
    public final f6c P;
    public yg4 Q;
    public int R;
    public ArrayList S;
    public final ArrayList T;
    public final ArrayList U;
    public final Stack V;
    public boolean W;
    public boolean a0;
    private final Path b0;
    public Layout c0;
    public SpannableStringBuilder d0;
    public int e0;
    public final Paint f0;
    private final Path g0;
    public final float[] h0;
    public Drawable i0;
    public int j0;
    public byte k0;
    public xg4 l0;
    public crc m0;
    public float n0;
    public float o0;
    public boolean p0;

    public ah4(Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.V = new Stack();
        this.b0 = new Path();
        this.f0 = new Paint(1);
        this.g0 = new Path();
        this.h0 = new float[8];
        this.k0 = (byte) 0;
        this.P = f6cVar;
    }

    public final void e(SpannableStringBuilder spannableStringBuilder) {
        wg4[] wg4VarArr;
        setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (getText() instanceof Spannable) {
            Spannable spannable = (Spannable) getText();
            for (wg4 wg4Var : (wg4[]) spannable.getSpans(0, spannable.length(), wg4.class)) {
                if (!TextUtils.isEmpty(wg4Var.a.a)) {
                    try {
                        ao2.c(spannable, spannable.getSpanStart(wg4Var), spannable.getSpanEnd(wg4Var), wg4Var.a.a);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public final void f() {
        this.p0 = false;
        this.k0 = (byte) 0;
        this.m0 = null;
        if (this.l0 != null) {
            this.l0 = null;
            invalidate();
        }
    }

    public final void g() {
        ah4 ah4Var;
        ArrayList arrayList = this.U;
        if (arrayList == null) {
            return;
        }
        Stack stack = this.V;
        stack.addAll(arrayList);
        arrayList.clear();
        if (!this.W && getLayout() != null && (getText() instanceof Spanned)) {
            ArrayList arrayList2 = this.S;
            short s = b7b.A;
            int measuredWidth = getMeasuredWidth();
            Layout layout = getLayout();
            if (measuredWidth <= 0) {
                measuredWidth = -2;
            }
            int i = measuredWidth;
            ah4Var = this;
            b7b.a(ah4Var, layout, 0, i, (Spanned) getText(), stack, arrayList, arrayList2);
        } else {
            ah4Var = this;
        }
        ah4Var.invalidate();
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
        rh9[] rh9VarArr;
        int i;
        float f2;
        float f3;
        int i2;
        float f4;
        float[] fArr;
        wg4[] wg4VarArr;
        Canvas canvas2 = canvas;
        Layout layout = getLayout();
        Layout layout2 = this.c0;
        ArrayList arrayList2 = this.T;
        if (layout != layout2) {
            this.c0 = layout;
            this.S = rh9.g(layout, this.S);
            arrayList2.clear();
            if (layout != null && (layout.getText() instanceof Spanned)) {
                Spanned spanned = (Spanned) layout.getText();
                for (wg4 wg4Var : (wg4[]) spanned.getSpans(0, spanned.length(), wg4.class)) {
                    int spanStart = spanned.getSpanStart(wg4Var);
                    int spanEnd = spanned.getSpanEnd(wg4Var);
                    if (spanStart >= 0 && spanEnd > spanStart) {
                        ?? obj = new Object();
                        obj.a = wg4Var;
                        int lineForOffset = layout.getLineForOffset(spanStart);
                        int lineForOffset2 = layout.getLineForOffset(Math.max(spanStart, spanEnd - 1));
                        obj.b = wg4Var.c() + layout.getLineTop(lineForOffset);
                        wg4Var.d.w = Math.max(0, (layout.getLineBottom(lineForOffset2) - wg4Var.b()) - obj.b);
                        arrayList2.add(obj);
                    }
                }
            }
            g();
        }
        float totalPaddingLeft = getTotalPaddingLeft() - getScrollX();
        float totalPaddingTop = getTotalPaddingTop() - getScrollY();
        Layout layout3 = getLayout();
        if (layout3 != null && (((arrayList = this.S) != null && !arrayList.isEmpty()) || !arrayList2.isEmpty())) {
            canvas2.save();
            canvas2.translate(totalPaddingLeft, totalPaddingTop);
            boolean z3 = layout3.getText() instanceof Spanned;
            f6c f6cVar = this.P;
            if (z3) {
                Spanned spanned2 = (Spanned) layout3.getText();
                rh9[] rh9VarArr2 = (rh9[]) spanned2.getSpans(0, spanned2.length(), rh9.class);
                if (rh9VarArr2.length != 0) {
                    int i3 = this.R;
                    if (i3 == 0) {
                        i3 = j6c.u0(j6c.Fd, f6cVar);
                    }
                    Drawable drawable = this.i0;
                    if (drawable == null) {
                        drawable = getContext().getResources().getDrawable(2131231979).mutate();
                        this.i0 = drawable;
                    }
                    if (this.j0 != i3) {
                        this.j0 = i3;
                        drawable.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
                    }
                    float width = layout3.getWidth();
                    float M = cm.M(5.0f);
                    int length = rh9VarArr2.length;
                    int i4 = 0;
                    while (i4 < length) {
                        rh9 rh9Var = rh9VarArr2[i4];
                        int spanStart2 = spanned2.getSpanStart(rh9Var);
                        int spanEnd2 = spanned2.getSpanEnd(rh9Var);
                        if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                            rh9VarArr = rh9VarArr2;
                            int lineForOffset3 = layout3.getLineForOffset(spanStart2);
                            int lineForOffset4 = layout3.getLineForOffset(Math.max(spanStart2, spanEnd2 - 1));
                            float M2 = cm.M(4.0f) + layout3.getLineTop(lineForOffset3);
                            float lineBottom = layout3.getLineBottom(lineForOffset4) - cm.M(4.0f);
                            f3 = M;
                            cm.P.set(0.0f, M2, width, lineBottom);
                            int i5 = 0;
                            while (true) {
                                f4 = M2;
                                fArr = this.h0;
                                if (i5 >= 8) {
                                    break;
                                }
                                fArr[i5] = f3;
                                i5++;
                                M2 = f4;
                            }
                            this.g0.rewind();
                            Path path = this.g0;
                            RectF rectF = cm.P;
                            f2 = width;
                            path.addRoundRect(rectF, fArr, Path.Direction.CW);
                            canvas2.save();
                            canvas2.clipPath(this.g0);
                            int p1 = j6c.p1(0.1f, i3);
                            int i6 = length;
                            Paint paint = this.f0;
                            paint.setColor(p1);
                            canvas2.drawRect(rectF, paint);
                            paint.setColor(i3);
                            i2 = i6;
                            canvas2.drawRect(0.0f, f4, cm.M(3.0f), lineBottom, paint);
                            canvas2.restore();
                            i = i3;
                            this.i0.setBounds((int) ((f2 - cm.M(4.0f)) - this.i0.getIntrinsicWidth()), (int) (cm.M(4.0f) + f4), (int) (f2 - cm.M(4.0f)), (int) (f4 + cm.M(4.0f) + this.i0.getIntrinsicHeight()));
                            this.i0.draw(canvas2);
                        } else {
                            rh9VarArr = rh9VarArr2;
                            i = i3;
                            f2 = width;
                            f3 = M;
                            i2 = length;
                        }
                        i4++;
                        length = i2;
                        rh9VarArr2 = rh9VarArr;
                        M = f3;
                        width = f2;
                        i3 = i;
                    }
                }
            }
            int u0 = j6c.u0(j6c.gl, f6cVar);
            int p12 = j6c.p1(0.5f, j6c.u0(j6c.Pc, f6cVar));
            int size = arrayList2.size();
            int i7 = 0;
            while (i7 < size) {
                int i8 = i7 + 1;
                xg4 xg4Var = (xg4) arrayList2.get(i7);
                canvas2.save();
                canvas2.translate(0.0f, xg4Var.b);
                rg7 rg7Var = xg4Var.a.d;
                float width2 = layout3.getWidth();
                if (this.l0 == xg4Var) {
                    f = width2;
                    z2 = true;
                } else {
                    f = width2;
                    z2 = false;
                }
                Canvas canvas3 = canvas2;
                rg7Var.k(canvas3, f, u0, p12, z2, 1.0f);
                canvas2 = canvas3;
                canvas2.restore();
                i7 = i8;
            }
            canvas2.restore();
        }
        ArrayList arrayList3 = this.U;
        if (arrayList3.isEmpty()) {
            super.onDraw(canvas);
            return;
        }
        canvas2.save();
        this.b0.rewind();
        int size2 = arrayList3.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj2 = arrayList3.get(i9);
            i9++;
            Rect bounds = ((b7b) obj2).getBounds();
            this.b0.addRect(bounds.left + totalPaddingLeft, bounds.top + totalPaddingTop, bounds.right + totalPaddingLeft, bounds.bottom + totalPaddingTop, Path.Direction.CW);
        }
        canvas2.clipPath(this.b0, Region.Op.DIFFERENCE);
        super.onDraw(canvas);
        canvas2.restore();
        if (((b7b) arrayList3.get(0)).f()) {
            canvas2.save();
            canvas2.clipPath(this.b0);
            this.b0.rewind();
            ((b7b) arrayList3.get(0)).e(this.b0);
            canvas2.clipPath(this.b0);
            super.onDraw(canvas);
            canvas2.restore();
        }
        if (((b7b) arrayList3.get(0)).n != -1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas2.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), null, 31);
        } else {
            canvas2.save();
        }
        canvas2.translate(totalPaddingLeft, totalPaddingTop + cm.M(2.0f));
        int size3 = arrayList3.size();
        int i10 = 0;
        while (i10 < size3) {
            Object obj3 = arrayList3.get(i10);
            i10++;
            b7b b7bVar = (b7b) obj3;
            b7bVar.h(getPaint().getColor());
            b7bVar.draw(canvas2);
        }
        if (z) {
            this.b0.rewind();
            ((b7b) arrayList3.get(0)).e(this.b0);
            canvas2.drawPath(this.b0, j6c.ym);
        }
        canvas2.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getCompoundPaddingLeft()) - getCompoundPaddingRight();
        if (this.d0 != null && size > 0 && size != this.e0) {
            this.e0 = size;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.d0);
            if ((h(spannableStringBuilder, rh9.class, size - cm.M(26.0f)) | h(spannableStringBuilder, wg4.class, size - cm.M(14.0f))) || getText() == null || getText().length() != this.d0.length()) {
                e(spannableStringBuilder);
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.c0 = null;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = null;
        invalidate();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah4.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAccentColor(int i) {
        if (this.R != i) {
            this.R = i;
            invalidate();
        }
    }

    public void setMonoCopier(yg4 yg4Var) {
        this.Q = yg4Var;
    }
}
