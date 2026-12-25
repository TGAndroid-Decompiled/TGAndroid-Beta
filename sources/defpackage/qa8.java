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
public final class qa8 extends HorizontalScrollView implements w6c {
    public int H;
    public int I;
    public int J;
    public int K;
    public final z6c L;
    public int M;
    public final io N;
    public final io O;
    public final LinearLayout.LayoutParams a;
    public final kx b;
    public w3d c;
    public final LinearLayout d;
    public y3d e;
    public int f;
    public int h;
    public float n;
    public final Paint r;
    public int s;
    public int w;
    public boolean x;
    public int y;

    public qa8(Context context, z6c z6cVar) {
        super(context);
        this.b = new kx(this, (byte) 2);
        this.h = 0;
        this.n = 0.0f;
        this.s = -10066330;
        this.w = 436207616;
        this.x = false;
        this.y = cn.M(52.0f);
        this.H = cn.M(8.0f);
        this.I = cn.M(2.0f);
        this.J = cn.M(12.0f);
        this.K = cn.M(24.0f);
        this.M = 0;
        k93 k93Var = k93.h;
        this.N = new io(350L, this, k93Var);
        this.O = new io(350L, this, k93Var);
        this.L = z6cVar;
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
        pa8 pa8Var = new pa8(this, getContext(), i);
        boolean z = true;
        pa8Var.setTextSize(1, 14.0f);
        pa8Var.setTypeface(cn.o());
        pa8Var.setTextColor(b(0.6f));
        pa8Var.setFocusable(true);
        pa8Var.setGravity(17);
        pa8Var.setText(charSequence);
        slf.b(pa8Var, 0.025f, 1.2f);
        pa8Var.setOnClickListener(new v0(this, i, (byte) 15));
        pa8Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        this.d.addView(pa8Var, eff.k(10.0f, 0.0f, 10.0f, 0.0f, -2, -2));
        if (i != this.h) {
            z = false;
        }
        pa8Var.setSelected(z);
    }

    public final int b(float f) {
        return mr2.p(d7c.u0(d7c.Fl, this.L), (int) (f * 255.0f));
    }

    public final void c() {
        this.d.removeAllViews();
        this.f = this.e.getAdapter().b();
        for (int i = 0; i < this.f; i++) {
            boolean z = this.e.getAdapter() instanceof h84;
            y3d y3dVar = this.e;
            if (z) {
                ((h84) y3dVar.getAdapter()).getClass();
                a(i, this.e.getAdapter().d(i));
            } else {
                a(i, y3dVar.getAdapter().d(i));
            }
        }
        e();
        getViewTreeObserver().addOnGlobalLayoutListener(new vr(this, (byte) 5));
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
            } else if (this.e.getAdapter() instanceof h84) {
                ((h84) this.e.getAdapter()).getClass();
                if (i == 1) {
                    f = 12.0f;
                } else {
                    f = 18.0f;
                }
                int M = cn.M(f);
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
                RectF rectF = cn.P;
                rectF.set(0.0f, height - this.I, linearLayout.getWidth(), height);
                float f3 = this.I / 2.0f;
                canvas.drawRoundRect(rectF, f3, f3, paint);
            }
            View childAt = linearLayout.getChildAt(this.h);
            if (childAt != null) {
                float paddingLeft = childAt.getPaddingLeft() + childAt.getLeft();
                float right = childAt.getRight() - childAt.getPaddingRight();
                int i3 = (this.n > 0.0f ? 1 : (this.n == 0.0f ? 0 : -1));
                io ioVar = this.O;
                io ioVar2 = this.N;
                if (i3 > 0 && (i = this.h) < this.f - 1) {
                    View childAt2 = linearLayout.getChildAt(i + 1);
                    float paddingLeft2 = childAt2.getPaddingLeft() + childAt2.getLeft();
                    float f4 = this.n;
                    float f5 = 1.0f - f4;
                    f = (paddingLeft * f5) + (paddingLeft2 * f4);
                    f2 = (f5 * right) + (f4 * (childAt2.getRight() - childAt2.getPaddingRight()));
                    ioVar2.f(true, f);
                    ioVar.f(true, f2);
                    if (childAt instanceof pa8) {
                        pa8 pa8Var = (pa8) childAt;
                        pa8Var.setTextColor(pa8Var.a.b(cn.V1(0.6f, 0.8f, 1.0f - this.n)));
                    }
                    if (childAt2 instanceof pa8) {
                        pa8 pa8Var2 = (pa8) childAt2;
                        pa8Var2.setTextColor(pa8Var2.a.b(cn.V1(0.6f, 0.8f, this.n)));
                    }
                } else {
                    f = ioVar2.f(false, paddingLeft);
                    f2 = ioVar.f(false, right);
                }
                if (this.H != 0) {
                    paint.setColor(this.s);
                    RectF rectF2 = cn.P;
                    rectF2.set(f - cn.M(11.0f), getPaddingTop(), f2 + cn.M(11.0f), height - getPaddingBottom());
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
            post(new p18(this, (byte) 10));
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

    public void setOnPageChangeListener(w3d w3dVar) {
        this.c = w3dVar;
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

    public void setViewPager(y3d y3dVar) {
        this.e = y3dVar;
        if (y3dVar.getAdapter() != null) {
            y3dVar.setOnPageChangeListener(this.b);
            c();
            return;
        }
        qac.g("ViewPager does not have adapter instance.");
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
                    rk4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
