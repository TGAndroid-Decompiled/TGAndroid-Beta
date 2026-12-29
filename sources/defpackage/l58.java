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
public final class l58 extends HorizontalScrollView implements rle {
    public int H;
    public int I;
    public int J;
    public int K;
    public final ule L;
    public int M;
    public final sn N;
    public final sn O;
    public final LinearLayout.LayoutParams a;
    public final uw b;
    public yif c;
    public final LinearLayout d;
    public ajf e;
    public int f;
    public int h;
    public float n;
    public final Paint r;
    public int s;
    public int w;
    public boolean x;
    public int y;

    public l58(Context context, ule uleVar) {
        super(context);
        this.b = new uw(this, (byte) 4);
        this.h = 0;
        this.n = 0.0f;
        this.s = -10066330;
        this.w = 436207616;
        this.x = false;
        this.y = nm.M(52.0f);
        this.H = nm.M(8.0f);
        this.I = nm.M(2.0f);
        this.J = nm.M(12.0f);
        this.K = nm.M(24.0f);
        this.M = 0;
        i63 i63Var = i63.h;
        this.N = new sn(350L, this, i63Var);
        this.O = new sn(350L, this, i63Var);
        this.L = uleVar;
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
        k58 k58Var = new k58(this, getContext(), i);
        boolean z = true;
        k58Var.setTextSize(1, 14.0f);
        k58Var.setTypeface(nm.o());
        k58Var.setTextColor(b(0.6f));
        k58Var.setFocusable(true);
        k58Var.setGravity(17);
        k58Var.setText(charSequence);
        u0i.b(k58Var, 0.025f, 1.2f);
        k58Var.setOnClickListener(new v0(this, i, (byte) 15));
        k58Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        this.d.addView(k58Var, euh.k(10.0f, 0.0f, 10.0f, 0.0f, -2, -2));
        if (i != this.h) {
            z = false;
        }
        k58Var.setSelected(z);
    }

    public final int b(float f) {
        return so2.p(yle.u0(yle.Fl, this.L), (int) (f * 255.0f));
    }

    public final void c() {
        this.d.removeAllViews();
        this.f = this.e.getAdapter().b();
        for (int i = 0; i < this.f; i++) {
            boolean z = this.e.getAdapter() instanceof p44;
            ajf ajfVar = this.e;
            if (z) {
                ((p44) ajfVar.getAdapter()).getClass();
                a(i, this.e.getAdapter().d(i));
            } else {
                a(i, ajfVar.getAdapter().d(i));
            }
        }
        e();
        getViewTreeObserver().addOnGlobalLayoutListener(new gr(this, (byte) 5));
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
            } else if (this.e.getAdapter() instanceof p44) {
                ((p44) this.e.getAdapter()).getClass();
                if (i == 1) {
                    f = 12.0f;
                } else {
                    f = 18.0f;
                }
                int M = nm.M(f);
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
                RectF rectF = nm.P;
                rectF.set(0.0f, height - this.I, linearLayout.getWidth(), height);
                float f3 = this.I / 2.0f;
                canvas.drawRoundRect(rectF, f3, f3, paint);
            }
            View childAt = linearLayout.getChildAt(this.h);
            if (childAt != null) {
                float paddingLeft = childAt.getPaddingLeft() + childAt.getLeft();
                float right = childAt.getRight() - childAt.getPaddingRight();
                int i3 = (this.n > 0.0f ? 1 : (this.n == 0.0f ? 0 : -1));
                sn snVar = this.O;
                sn snVar2 = this.N;
                if (i3 > 0 && (i = this.h) < this.f - 1) {
                    View childAt2 = linearLayout.getChildAt(i + 1);
                    float paddingLeft2 = childAt2.getPaddingLeft() + childAt2.getLeft();
                    float f4 = this.n;
                    float f5 = 1.0f - f4;
                    f = (paddingLeft * f5) + (paddingLeft2 * f4);
                    f2 = (f5 * right) + (f4 * (childAt2.getRight() - childAt2.getPaddingRight()));
                    snVar2.f(true, f);
                    snVar.f(true, f2);
                    if (childAt instanceof k58) {
                        k58 k58Var = (k58) childAt;
                        k58Var.setTextColor(k58Var.a.b(nm.V1(0.6f, 0.8f, 1.0f - this.n)));
                    }
                    if (childAt2 instanceof k58) {
                        k58 k58Var2 = (k58) childAt2;
                        k58Var2.setTextColor(k58Var2.a.b(nm.V1(0.6f, 0.8f, this.n)));
                    }
                } else {
                    f = snVar2.f(false, paddingLeft);
                    f2 = snVar.f(false, right);
                }
                if (this.H != 0) {
                    paint.setColor(this.s);
                    RectF rectF2 = nm.P;
                    rectF2.set(f - nm.M(11.0f), getPaddingTop(), f2 + nm.M(11.0f), height - getPaddingBottom());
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
            post(new kv7(this, (byte) 12));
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

    public void setOnPageChangeListener(yif yifVar) {
        this.c = yifVar;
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

    public void setViewPager(ajf ajfVar) {
        this.e = ajfVar;
        if (ajfVar.getAdapter() != null) {
            ajfVar.setOnPageChangeListener(this.b);
            c();
            return;
        }
        rfe.b("ViewPager does not have adapter instance.");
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
                    ug4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
