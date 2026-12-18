package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
public abstract class sn0 extends bn9 {
    public int j3;
    public int k3;
    public boolean l3;
    public int m3;
    public boolean n3;

    public int G1() {
        return cm.M(203.0f);
    }

    public final void H1() {
        if (getLayoutParams() == null) {
            return;
        }
        if (hwa.f()) {
            this.j3 = G1();
            ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = -this.j3;
            return;
        }
        this.j3 = 0;
        ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = 0;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        if (this.j3 != 0 && !e1()) {
            canvas.clipRect(0, this.j3, getMeasuredWidth(), getMeasuredHeight() + this.m3);
            super.dispatchDraw(canvas);
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public boolean drawChild(Canvas canvas, View view, long j) {
        if (view.getY() + view.getMeasuredHeight() < this.j3 && !this.n3 && !e1()) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        this.n3 = true;
        super.e(canvas, rectF);
        this.n3 = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        H1();
    }

    @Override
    public void onMeasure(int i, int i2) {
        this.l3 = true;
        H1();
        super.setPadding(getPaddingLeft(), this.k3 + this.j3, getPaddingRight(), getPaddingBottom());
        this.l3 = false;
        super.onMeasure(i, i2);
    }

    @Override
    public void requestLayout() {
        if (this.l3) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.k3 = i2;
        super.setPadding(i, i2 + this.j3, i3, i4);
    }
}
