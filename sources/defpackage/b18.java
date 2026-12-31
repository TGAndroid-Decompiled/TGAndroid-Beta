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
public final class b18 extends HorizontalScrollView implements tue {
    public int H;
    public int I;
    public int J;
    public int K;
    public final wue L;
    public int M;
    public final un N;
    public final un O;
    public final LinearLayout.LayoutParams a;
    public final sw b;
    public crf c;
    public final LinearLayout d;
    public erf e;
    public int f;
    public int h;
    public float n;
    public final Paint r;
    public int s;
    public int w;
    public boolean x;
    public int y;

    public b18(Context context, wue wueVar) {
        super(context);
        this.b = new sw(this, (byte) 4);
        this.h = 0;
        this.n = 0.0f;
        this.s = -10066330;
        this.w = 436207616;
        this.x = false;
        this.y = pm.M(52.0f);
        this.H = pm.M(8.0f);
        this.I = pm.M(2.0f);
        this.J = pm.M(12.0f);
        this.K = pm.M(24.0f);
        this.M = 0;
        t43 t43Var = t43.h;
        this.N = new un(350L, this, t43Var);
        this.O = new un(350L, this, t43Var);
        this.L = wueVar;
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
        a18 a18Var = new a18(this, getContext(), i);
        boolean z = true;
        a18Var.setTextSize(1, 14.0f);
        a18Var.setTypeface(pm.o());
        a18Var.setTextColor(b(0.6f));
        a18Var.setFocusable(true);
        a18Var.setGravity(17);
        a18Var.setText(charSequence);
        u8i.b(a18Var, 0.025f, 1.2f);
        a18Var.setOnClickListener(new v0(this, i, (byte) 15));
        a18Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        this.d.addView(a18Var, g2i.k(10.0f, 0.0f, 10.0f, 0.0f, -2, -2));
        if (i != this.h) {
            z = false;
        }
        a18Var.setSelected(z);
    }

    public final int b(float f) {
        return en2.p(ave.u0(ave.Fl, this.L), (int) (f * 255.0f));
    }

    public final void c() {
        this.d.removeAllViews();
        this.f = this.e.getAdapter().b();
        for (int i = 0; i < this.f; i++) {
            boolean z = this.e.getAdapter() instanceof u24;
            erf erfVar = this.e;
            if (z) {
                ((u24) erfVar.getAdapter()).getClass();
                a(i, this.e.getAdapter().d(i));
            } else {
                a(i, erfVar.getAdapter().d(i));
            }
        }
        e();
        getViewTreeObserver().addOnGlobalLayoutListener(new ir(this, (byte) 5));
    }

    public final void d(int i, int i2) {
        View childAt;
        if (this.f != 0 && (childAt = this.d.getChildAt(i)) != null) {
            int left = childAt.getLeft() + i2;
            if (i > 0 || i2 > 0) {
                left -= this.y;
            }
            if (left != this.M) {
                this.M = left;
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
            } else if (this.e.getAdapter() instanceof u24) {
                ((u24) this.e.getAdapter()).getClass();
                if (i == 1) {
                    f = 12.0f;
                } else {
                    f = 18.0f;
                }
                int M = pm.M(f);
                childAt.setPadding(M, 0, M, 0);
            } else {
                int i2 = this.K;
                childAt.setPadding(i2, 0, i2, 0);
            }
        }
    }

    public int getDividerPadding() {
        return this.J;
    }

    public int getIndicatorColor() {
        return this.s;
    }

    public int getIndicatorHeight() {
        return this.H;
    }

    public int getScrollOffset() {
        return this.y;
    }

    public boolean getShouldExpand() {
        return this.x;
    }

    public int getTabPaddingLeftRight() {
        return this.K;
    }

    public int getUnderlineColor() {
        return this.w;
    }

    public int getUnderlineHeight() {
        return this.I;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        if (!isInEditMode() && this.f != 0) {
            int height = getHeight();
            int i2 = this.I;
            LinearLayout linearLayout = this.d;
            Paint paint = this.r;
            if (i2 != 0) {
                paint.setColor(this.w);
                RectF rectF = pm.P;
                rectF.set(0.0f, height - this.I, linearLayout.getWidth(), height);
                float f3 = this.I / 2.0f;
                canvas.drawRoundRect(rectF, f3, f3, paint);
            }
            View childAt = linearLayout.getChildAt(this.h);
            if (childAt != null) {
                float paddingLeft = childAt.getPaddingLeft() + childAt.getLeft();
                float right = childAt.getRight() - childAt.getPaddingRight();
                int i3 = (this.n > 0.0f ? 1 : (this.n == 0.0f ? 0 : -1));
                un unVar = this.O;
                un unVar2 = this.N;
                if (i3 > 0 && (i = this.h) < this.f - 1) {
                    View childAt2 = linearLayout.getChildAt(i + 1);
                    float paddingLeft2 = childAt2.getPaddingLeft() + childAt2.getLeft();
                    float f4 = this.n;
                    float f5 = 1.0f - f4;
                    f = (paddingLeft * f5) + (paddingLeft2 * f4);
                    f2 = (f5 * right) + (f4 * (childAt2.getRight() - childAt2.getPaddingRight()));
                    unVar2.f(true, f);
                    unVar.f(true, f2);
                    if (childAt instanceof a18) {
                        a18 a18Var = (a18) childAt;
                        a18Var.setTextColor(a18Var.a.b(pm.V1(0.6f, 0.8f, 1.0f - this.n)));
                    }
                    if (childAt2 instanceof a18) {
                        a18 a18Var2 = (a18) childAt2;
                        a18Var2.setTextColor(a18Var2.a.b(pm.V1(0.6f, 0.8f, this.n)));
                    }
                } else {
                    f = unVar2.f(false, paddingLeft);
                    f2 = unVar.f(false, right);
                }
                if (this.H != 0) {
                    paint.setColor(this.s);
                    RectF rectF2 = pm.P;
                    rectF2.set(f - pm.M(11.0f), getPaddingTop(), f2 + pm.M(11.0f), height - getPaddingBottom());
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
            post(new sr7(this, (byte) 9));
        }
    }

    public void setDividerPadding(int i) {
        this.J = i;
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
        this.H = i;
        invalidate();
    }

    public void setOnPageChangeListener(crf crfVar) {
        this.c = crfVar;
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
        this.K = i;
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
        this.I = i;
        invalidate();
    }

    public void setViewPager(erf erfVar) {
        this.e = erfVar;
        if (erfVar.getAdapter() != null) {
            erfVar.setOnPageChangeListener(this.b);
            c();
            return;
        }
        une.b("ViewPager does not have adapter instance.");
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
                    qe4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
