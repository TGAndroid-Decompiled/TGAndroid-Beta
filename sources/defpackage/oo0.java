package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
public abstract class oo0 extends oo9 {
    public int i3;
    public int j3;
    public boolean k3;
    public int l3;
    public boolean m3;

    public int I1() {
        return an.M(203.0f);
    }

    public final void J1() {
        if (getLayoutParams() == null) {
            return;
        }
        if (pxa.f()) {
            this.i3 = I1();
            ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = -this.i3;
            return;
        }
        this.i3 = 0;
        ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = 0;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        if (this.i3 != 0 && !f1()) {
            canvas.clipRect(0, this.i3, getMeasuredWidth(), getMeasuredHeight() + this.l3);
            super.dispatchDraw(canvas);
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public boolean drawChild(Canvas canvas, View view, long j) {
        if (view.getY() + view.getMeasuredHeight() < this.i3 && !this.m3 && !f1()) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        this.m3 = true;
        super.e(canvas, rectF);
        this.m3 = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        J1();
    }

    @Override
    public void onMeasure(int i, int i2) {
        this.k3 = true;
        J1();
        super.setPadding(getPaddingLeft(), this.j3 + this.i3, getPaddingRight(), getPaddingBottom());
        this.k3 = false;
        super.onMeasure(i, i2);
    }

    @Override
    public void requestLayout() {
        if (this.k3) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.j3 = i2;
        super.setPadding(i, i2 + this.i3, i3, i4);
    }
}
