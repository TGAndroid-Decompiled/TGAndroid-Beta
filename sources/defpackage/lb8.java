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
public final class lb8 extends HorizontalScrollView implements hrd {
    public int H;
    public int I;
    public int J;
    public int K;
    public final krd L;
    public int M;
    public final go N;
    public final go O;
    public final LinearLayout.LayoutParams a;
    public final ix b;
    public noe c;
    public final LinearLayout d;
    public poe e;
    public int f;
    public int h;
    public float n;
    public final Paint r;
    public int s;
    public int w;
    public boolean x;
    public int y;

    public lb8(Context context, krd krdVar) {
        super(context);
        this.b = new ix(this, (byte) 2);
        this.h = 0;
        this.n = 0.0f;
        this.s = -10066330;
        this.w = 436207616;
        this.x = false;
        this.y = an.M(52.0f);
        this.H = an.M(8.0f);
        this.I = an.M(2.0f);
        this.J = an.M(12.0f);
        this.K = an.M(24.0f);
        this.M = 0;
        d93 d93Var = d93.h;
        this.N = new go(350L, this, d93Var);
        this.O = new go(350L, this, d93Var);
        this.L = krdVar;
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
        kb8 kb8Var = new kb8(this, getContext(), i);
        boolean z = true;
        kb8Var.setTextSize(1, 14.0f);
        kb8Var.setTypeface(an.o());
        kb8Var.setTextColor(b(0.6f));
        kb8Var.setFocusable(true);
        kb8Var.setGravity(17);
        kb8Var.setText(charSequence);
        m6h.b(kb8Var, 0.025f, 1.2f);
        kb8Var.setOnClickListener(new v0(this, i, (byte) 15));
        kb8Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        this.d.addView(kb8Var, tzg.k(10.0f, 0.0f, 10.0f, 0.0f, -2, -2));
        if (i != this.h) {
            z = false;
        }
        kb8Var.setSelected(z);
    }

    public final int b(float f) {
        return gr2.p(ord.u0(ord.Fl, this.L), (int) (f * 255.0f));
    }

    public final void c() {
        this.d.removeAllViews();
        this.f = this.e.getAdapter().b();
        for (int i = 0; i < this.f; i++) {
            boolean z = this.e.getAdapter() instanceof d84;
            poe poeVar = this.e;
            if (z) {
                ((d84) poeVar.getAdapter()).getClass();
                a(i, this.e.getAdapter().d(i));
            } else {
                a(i, poeVar.getAdapter().d(i));
            }
        }
        e();
        getViewTreeObserver().addOnGlobalLayoutListener(new tr(this, (byte) 5));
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
            } else if (this.e.getAdapter() instanceof d84) {
                ((d84) this.e.getAdapter()).getClass();
                if (i == 1) {
                    f = 12.0f;
                } else {
                    f = 18.0f;
                }
                int M = an.M(f);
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
                RectF rectF = an.P;
                rectF.set(0.0f, height - this.I, linearLayout.getWidth(), height);
                float f3 = this.I / 2.0f;
                canvas.drawRoundRect(rectF, f3, f3, paint);
            }
            View childAt = linearLayout.getChildAt(this.h);
            if (childAt != null) {
                float paddingLeft = childAt.getPaddingLeft() + childAt.getLeft();
                float right = childAt.getRight() - childAt.getPaddingRight();
                int i3 = (this.n > 0.0f ? 1 : (this.n == 0.0f ? 0 : -1));
                go goVar = this.O;
                go goVar2 = this.N;
                if (i3 > 0 && (i = this.h) < this.f - 1) {
                    View childAt2 = linearLayout.getChildAt(i + 1);
                    float paddingLeft2 = childAt2.getPaddingLeft() + childAt2.getLeft();
                    float f4 = this.n;
                    float f5 = 1.0f - f4;
                    f = (paddingLeft * f5) + (paddingLeft2 * f4);
                    f2 = (f5 * right) + (f4 * (childAt2.getRight() - childAt2.getPaddingRight()));
                    goVar2.f(true, f);
                    goVar.f(true, f2);
                    if (childAt instanceof kb8) {
                        kb8 kb8Var = (kb8) childAt;
                        kb8Var.setTextColor(kb8Var.a.b(an.V1(0.6f, 0.8f, 1.0f - this.n)));
                    }
                    if (childAt2 instanceof kb8) {
                        kb8 kb8Var2 = (kb8) childAt2;
                        kb8Var2.setTextColor(kb8Var2.a.b(an.V1(0.6f, 0.8f, this.n)));
                    }
                } else {
                    f = goVar2.f(false, paddingLeft);
                    f2 = goVar.f(false, right);
                }
                if (this.H != 0) {
                    paint.setColor(this.s);
                    RectF rectF2 = an.P;
                    rectF2.set(f - an.M(11.0f), getPaddingTop(), f2 + an.M(11.0f), height - getPaddingBottom());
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
            post(new s28(this, (byte) 8));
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

    public void setOnPageChangeListener(noe noeVar) {
        this.c = noeVar;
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

    public void setViewPager(poe poeVar) {
        this.e = poeVar;
        if (poeVar.getAdapter() != null) {
            poeVar.setOnPageChangeListener(this.b);
            c();
            return;
        }
        dld.b("ViewPager does not have adapter instance.");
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
                    mk4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
