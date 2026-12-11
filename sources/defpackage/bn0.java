package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
public abstract class bn0 extends ye9 {
    public int g3;
    public int h3;
    public boolean i3;
    public int j3;
    public boolean k3;

    public int G1() {
        return am.M(203.0f);
    }

    public final void H1() {
        if (getLayoutParams() == null) {
            return;
        }
        if (uma.f()) {
            this.g3 = G1();
            ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = -this.g3;
            return;
        }
        this.g3 = 0;
        ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = 0;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        if (this.g3 != 0 && !e1()) {
            canvas.clipRect(0, this.g3, getMeasuredWidth(), getMeasuredHeight() + this.j3);
            super.dispatchDraw(canvas);
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public boolean drawChild(Canvas canvas, View view, long j) {
        if (view.getY() + view.getMeasuredHeight() < this.g3 && !this.k3 && !e1()) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        this.k3 = true;
        super.f(canvas, rectF);
        this.k3 = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        H1();
    }

    @Override
    public void onMeasure(int i, int i2) {
        this.i3 = true;
        H1();
        super.setPadding(getPaddingLeft(), this.h3 + this.g3, getPaddingRight(), getPaddingBottom());
        this.i3 = false;
        super.onMeasure(i, i2);
    }

    @Override
    public void requestLayout() {
        if (this.i3) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.h3 = i2;
        super.setPadding(i, i2 + this.g3, i3, i4);
    }
}
