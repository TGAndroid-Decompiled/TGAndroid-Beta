package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;
public final class sj6 extends db4 {
    public final hj6 v0;
    public int w0;
    public int x0;
    public boolean y0;
    public gj6 z0;

    public sj6(Context context, PointF pointF, int i, gj6 gj6Var, float f, int i2) {
        super(context, pointF);
        hj6 hj6Var = new hj6(context, f);
        this.v0 = hj6Var;
        hj6Var.setMaxWidth(i2);
        this.z0 = gj6Var;
        hj6Var.b(i, gj6Var, false);
        m();
        this.x0 = 3;
        hj6Var.c(3, this.w0);
        addView(hj6Var, tzg.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override
    public final cb4 a() {
        return new rj6(this, getContext());
    }

    public int getColor() {
        return this.w0;
    }

    @Override
    public float getMaxScale() {
        return 1.5f;
    }

    public int getNextType() {
        int i = this.x0 + 1;
        if (i == 4) {
            return !this.y0 ? 1 : 0;
        }
        return i;
    }

    @Override
    public mn9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (an.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float scale2 = getScale();
        float M2 = (an.M(64.0f) / scaleX) + (scale2 * getMeasuredHeight());
        float u = de9.u(M, 2.0f, getPositionX(), scaleX);
        return new mn9(u, de9.u(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + u) - u, M2 * scaleX);
    }

    @Override
    public float getStickyPaddingBottom() {
        return this.v0.h;
    }

    @Override
    public float getStickyPaddingLeft() {
        return this.v0.f;
    }

    @Override
    public float getStickyPaddingRight() {
        return this.v0.f;
    }

    @Override
    public float getStickyPaddingTop() {
        return this.v0.h;
    }

    public int getType() {
        return this.x0;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        k();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        k();
    }

    public void setColor(int i) {
        this.y0 = true;
        this.w0 = i;
    }

    public void setMaxWidth(int i) {
        this.v0.setMaxWidth(i);
    }

    public void setType(int i) {
        this.x0 = i;
        this.v0.c(i, this.w0);
    }
}
