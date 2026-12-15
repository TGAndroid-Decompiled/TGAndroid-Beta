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
public final class g38 extends HorizontalScrollView implements oxb {
    public int E;
    public int F;
    public int G;
    public int H;
    public final rxb I;
    public int J;
    public final gn K;
    public final gn L;
    public final LinearLayout.LayoutParams a;
    public final iw b;
    public dsc c;
    public final LinearLayout d;
    public fsc e;
    public int f;
    public int h;
    public float n;
    public final Paint r;
    public int s;
    public int w;
    public boolean x;
    public int y;

    public g38(Context context, rxb rxbVar) {
        super(context);
        this.b = new iw(this, (byte) 2);
        this.h = 0;
        this.n = 0.0f;
        this.s = -10066330;
        this.w = 436207616;
        this.x = false;
        this.y = bm.M(52.0f);
        this.E = bm.M(8.0f);
        this.F = bm.M(2.0f);
        this.G = bm.M(12.0f);
        this.H = bm.M(24.0f);
        this.J = 0;
        f73 f73Var = f73.h;
        this.K = new gn(350L, this, f73Var);
        this.L = new gn(350L, this, f73Var);
        this.I = rxbVar;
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
        f38 f38Var = new f38(this, getContext(), i);
        boolean z = true;
        f38Var.setTextSize(1, 14.0f);
        f38Var.setTypeface(bm.o());
        f38Var.setTextColor(b(0.6f));
        f38Var.setFocusable(true);
        f38Var.setGravity(17);
        f38Var.setText(charSequence);
        h9f.b(f38Var, 0.025f, 1.2f);
        f38Var.setOnClickListener(new w0(this, i, (byte) 15));
        f38Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        this.d.addView(f38Var, x2f.k(10.0f, 0.0f, 10.0f, 0.0f, -2, -2));
        if (i != this.h) {
            z = false;
        }
        f38Var.setSelected(z);
    }

    public final int b(float f) {
        return hp2.o(vxb.u0(vxb.Fl, this.I), (int) (f * 255.0f));
    }

    public final void c() {
        this.d.removeAllViews();
        this.f = this.e.getAdapter().b();
        for (int i = 0; i < this.f; i++) {
            boolean z = this.e.getAdapter() instanceof g44;
            fsc fscVar = this.e;
            if (z) {
                ((g44) fscVar.getAdapter()).getClass();
                a(i, this.e.getAdapter().d(i));
            } else {
                a(i, fscVar.getAdapter().d(i));
            }
        }
        e();
        getViewTreeObserver().addOnGlobalLayoutListener(new uq(this, (byte) 5));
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
            } else if (this.e.getAdapter() instanceof g44) {
                ((g44) this.e.getAdapter()).getClass();
                if (i == 1) {
                    f = 12.0f;
                } else {
                    f = 18.0f;
                }
                int M = bm.M(f);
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
                RectF rectF = bm.P;
                rectF.set(0.0f, height - this.F, linearLayout.getWidth(), height);
                float f = this.F / 2.0f;
                canvas.drawRoundRect(rectF, f, f, paint);
            }
            View childAt = linearLayout.getChildAt(this.h);
            if (childAt != null) {
                float paddingLeft = childAt.getPaddingLeft() + childAt.getLeft();
                float right = childAt.getRight() - childAt.getPaddingRight();
                int i3 = (this.n > 0.0f ? 1 : (this.n == 0.0f ? 0 : -1));
                gn gnVar = this.L;
                gn gnVar2 = this.K;
                if (i3 > 0 && (i = this.h) < this.f - 1) {
                    View childAt2 = linearLayout.getChildAt(i + 1);
                    float paddingLeft2 = childAt2.getPaddingLeft() + childAt2.getLeft();
                    float f2 = this.n;
                    float f3 = 1.0f - f2;
                    e = (paddingLeft * f3) + (paddingLeft2 * f2);
                    e2 = (f3 * right) + (f2 * (childAt2.getRight() - childAt2.getPaddingRight()));
                    gnVar2.e(true, e);
                    gnVar.e(true, e2);
                    if (childAt instanceof f38) {
                        f38 f38Var = (f38) childAt;
                        f38Var.setTextColor(f38Var.a.b(bm.U1(0.6f, 0.8f, 1.0f - this.n)));
                    }
                    if (childAt2 instanceof f38) {
                        f38 f38Var2 = (f38) childAt2;
                        f38Var2.setTextColor(f38Var2.a.b(bm.U1(0.6f, 0.8f, this.n)));
                    }
                } else {
                    e = gnVar2.e(false, paddingLeft);
                    e2 = gnVar.e(false, right);
                }
                if (this.E != 0) {
                    paint.setColor(this.s);
                    RectF rectF2 = bm.P;
                    rectF2.set(e - bm.M(11.0f), getPaddingTop(), e2 + bm.M(11.0f), height - getPaddingBottom());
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
            post(new e38(this, (byte) 0));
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

    public void setOnPageChangeListener(dsc dscVar) {
        this.c = dscVar;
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

    public void setViewPager(fsc fscVar) {
        this.e = fscVar;
        if (fscVar.getAdapter() != null) {
            fscVar.setOnPageChangeListener(this.b);
            c();
            return;
        }
        irb.b("ViewPager does not have adapter instance.");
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
                    zf4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
