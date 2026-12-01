package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
public abstract class dm0 extends ub9 {
    public int f3;
    public int g3;
    public boolean h3;
    public int i3;
    public boolean j3;

    public int F1() {
        return gl.M(203.0f);
    }

    public final void G1() {
        if (getLayoutParams() == null) {
            return;
        }
        if (wja.f()) {
            this.f3 = F1();
            ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = -this.f3;
            return;
        }
        this.f3 = 0;
        ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = 0;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        if (this.f3 != 0 && !d1()) {
            canvas.clipRect(0, this.f3, getMeasuredWidth(), getMeasuredHeight() + this.i3);
            super.dispatchDraw(canvas);
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public boolean drawChild(Canvas canvas, View view, long j) {
        if (view.getY() + view.getMeasuredHeight() < this.f3 && !this.j3 && !d1()) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        this.j3 = true;
        super.e(canvas, rectF);
        this.j3 = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        G1();
    }

    @Override
    public void onMeasure(int i, int i2) {
        this.h3 = true;
        G1();
        super.setPadding(getPaddingLeft(), this.g3 + this.f3, getPaddingRight(), getPaddingBottom());
        this.h3 = false;
        super.onMeasure(i, i2);
    }

    @Override
    public void requestLayout() {
        if (this.h3) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.g3 = i2;
        super.setPadding(i, i2 + this.f3, i3, i4);
    }
}
