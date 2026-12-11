package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class e28 extends HorizontalScrollView implements bwb {
    public int E;
    public int F;
    public int G;
    public int H;
    public final ewb I;
    public int J;
    public final fn K;
    public final fn L;
    public final LinearLayout.LayoutParams a;
    public final hw b;
    public kqc c;
    public final LinearLayout d;
    public mqc e;
    public int f;
    public int h;
    public float n;
    public final Paint r;
    public int s;
    public int w;
    public boolean x;
    public int y;

    public e28(Context context, ewb ewbVar) {
        super(context);
        this.b = new hw(this, (byte) 2);
        this.h = 0;
        this.n = 0.0f;
        this.s = -10066330;
        this.w = 436207616;
        this.x = false;
        this.y = am.M(52.0f);
        this.E = am.M(8.0f);
        this.F = am.M(2.0f);
        this.G = am.M(12.0f);
        this.H = am.M(24.0f);
        this.J = 0;
        r63 r63Var = r63.h;
        this.K = new fn(350L, this, r63Var);
        this.L = new fn(350L, this, r63Var);
        this.I = ewbVar;
        setFillViewport(true);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(linearLayout);
        Paint paint = new Paint();
        this.r = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.a = new LinearLayout.LayoutParams(-2, -1);
    }

    public final void a(int i, CharSequence charSequence) {
        d28 d28Var = new d28(this, getContext(), i);
        boolean z = true;
        d28Var.setTextSize(1, 14.0f);
        d28Var.setTypeface(am.o());
        d28Var.setTextColor(b(0.6f));
        d28Var.setFocusable(true);
        d28Var.setGravity(17);
        d28Var.setText(charSequence);
        n7f.b(d28Var, 0.025f, 1.2f);
        d28Var.setOnClickListener(new w0(this, i, (byte) 15));
        d28Var.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        this.d.addView(d28Var, b1f.k(10.0f, 0.0f, 10.0f, 0.0f, -2, -2));
        if (i != this.h) {
            z = false;
        }
        d28Var.setSelected(z);
    }

    public final int b(float f) {
        return vo2.o(jwb.w0(jwb.Ll, this.I), (int) (f * 255.0f));
    }

    public final void c() {
        this.d.removeAllViews();
        this.f = this.e.getAdapter().b();
        for (int i = 0; i < this.f; i++) {
            boolean z = this.e.getAdapter() instanceof s34;
            mqc mqcVar = this.e;
            if (z) {
                ((s34) mqcVar.getAdapter()).getClass();
                a(i, this.e.getAdapter().d(i));
            } else {
                a(i, mqcVar.getAdapter().d(i));
            }
        }
        e();
        getViewTreeObserver().addOnGlobalLayoutListener(new tq(this, (byte) 5));
    }

    public final void d(int i, int i2) {
        View childAt;
        if (this.f != 0 && (childAt = this.d.getChildAt(i)) != null) {
            int left = childAt.getLeft() + i2;
            if (i > 0 || i2 > 0) {
                left -= this.y;
            }
            if (left != this.J) {
                this.J = left;
                scrollTo(left, 0);
            }
        }
    }

    public final void e() {
        float f;
        for (int i = 0; i < this.f; i++) {
            View childAt = this.d.getChildAt(i);
            childAt.setLayoutParams(this.a);
            if (this.x) {
                childAt.setPadding(0, 0, 0, 0);
                childAt.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
            } else if (this.e.getAdapter() instanceof s34) {
                ((s34) this.e.getAdapter()).getClass();
                if (i == 1) {
                    f = 12.0f;
                } else {
                    f = 18.0f;
                }
                int M = am.M(f);
                childAt.setPadding(M, 0, M, 0);
            } else {
                int i2 = this.H;
                childAt.setPadding(i2, 0, i2, 0);
            }
        }
    }

    public int getDividerPadding() {
        return this.G;
    }

    public int getIndicatorColor() {
        return this.s;
    }

    public int getIndicatorHeight() {
        return this.E;
    }

    public int getScrollOffset() {
        return this.y;
    }

    public boolean getShouldExpand() {
        return this.x;
    }

    public int getTabPaddingLeftRight() {
        return this.H;
    }

    public int getUnderlineColor() {
        return this.w;
    }

    public int getUnderlineHeight() {
        return this.F;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float e;
        float e2;
        int i;
        if (!isInEditMode() && this.f != 0) {
            int height = getHeight();
            int i2 = this.F;
            LinearLayout linearLayout = this.d;
            Paint paint = this.r;
            if (i2 != 0) {
                paint.setColor(this.w);
                RectF rectF = am.P;
                rectF.set(0.0f, height - this.F, linearLayout.getWidth(), height);
                float f = this.F / 2.0f;
                canvas.drawRoundRect(rectF, f, f, paint);
            }
            View childAt = linearLayout.getChildAt(this.h);
            if (childAt != null) {
                float paddingLeft = childAt.getPaddingLeft() + childAt.getLeft();
                float right = childAt.getRight() - childAt.getPaddingRight();
                int i3 = (this.n > 0.0f ? 1 : (this.n == 0.0f ? 0 : -1));
                fn fnVar = this.L;
                fn fnVar2 = this.K;
                if (i3 > 0 && (i = this.h) < this.f - 1) {
                    View childAt2 = linearLayout.getChildAt(i + 1);
                    float paddingLeft2 = childAt2.getPaddingLeft() + childAt2.getLeft();
                    float f2 = this.n;
                    float f3 = 1.0f - f2;
                    e = (paddingLeft * f3) + (paddingLeft2 * f2);
                    e2 = (f3 * right) + (f2 * (childAt2.getRight() - childAt2.getPaddingRight()));
                    fnVar2.e(true, e);
                    fnVar.e(true, e2);
                    if (childAt instanceof d28) {
                        d28 d28Var = (d28) childAt;
                        d28Var.setTextColor(d28Var.a.b(am.U1(0.6f, 0.8f, 1.0f - this.n)));
                    }
                    if (childAt2 instanceof d28) {
                        d28 d28Var2 = (d28) childAt2;
                        d28Var2.setTextColor(d28Var2.a.b(am.U1(0.6f, 0.8f, this.n)));
                    }
                } else {
                    e = fnVar2.e(false, paddingLeft);
                    e2 = fnVar.e(false, right);
                }
                if (this.E != 0) {
                    paint.setColor(this.s);
                    RectF rectF2 = am.P;
                    rectF2.set(e - am.M(11.0f), getPaddingTop(), e2 + am.M(11.0f), height - getPaddingBottom());
                    rectF2.offset(getPaddingLeft(), 0.0f);
                    canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
                }
            }
            super.onDraw(canvas);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.x && View.MeasureSpec.getMode(i) != 0) {
            this.d.measure(getMeasuredWidth() | 1073741824, i2);
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (!this.x) {
            post(new qa7(this, (byte) 28));
        }
    }

    public void setDividerPadding(int i) {
        this.G = i;
        invalidate();
    }

    public void setIndicatorColor(int i) {
        this.s = i;
        invalidate();
    }

    public void setIndicatorColorResource(int i) {
        this.s = getResources().getColor(i);
        invalidate();
    }

    public void setIndicatorHeight(int i) {
        this.E = i;
        invalidate();
    }

    public void setOnPageChangeListener(kqc kqcVar) {
        this.c = kqcVar;
    }

    public void setScrollOffset(int i) {
        this.y = i;
        invalidate();
    }

    public void setShouldExpand(boolean z) {
        this.x = z;
        this.d.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        e();
        requestLayout();
    }

    public void setTabPaddingLeftRight(int i) {
        this.H = i;
        e();
    }

    public void setUnderlineColor(int i) {
        this.w = i;
        invalidate();
    }

    public void setUnderlineColorResource(int i) {
        this.w = getResources().getColor(i);
        invalidate();
    }

    public void setUnderlineHeight(int i) {
        this.F = i;
        invalidate();
    }

    public void setViewPager(mqc mqcVar) {
        this.e = mqcVar;
        if (mqcVar.getAdapter() != null) {
            mqcVar.setOnPageChangeListener(this.b);
            c();
            return;
        }
        xpb.d("ViewPager does not have adapter instance.");
    }

    @Override
    public final void updateColors() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            for (int i = 0; i < linearLayout.getChildCount(); i++) {
                try {
                    View childAt = linearLayout.getChildAt(i);
                    childAt.setSelected(childAt.isSelected());
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
