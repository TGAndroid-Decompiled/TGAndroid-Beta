package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;
public final class v76 extends q44 {
    public final k76 s0;
    public int t0;
    public int u0;
    public boolean v0;
    public j76 w0;

    public v76(Context context, PointF pointF, int i, j76 j76Var, float f, int i2) {
        super(context, pointF);
        k76 k76Var = new k76(context, f);
        this.s0 = k76Var;
        k76Var.setMaxWidth(i2);
        this.w0 = j76Var;
        k76Var.b(i, j76Var, false);
        m();
        this.u0 = 3;
        k76Var.c(3, this.t0);
        addView(k76Var, que.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override
    public final p44 a() {
        return new u76(this, getContext());
    }

    public int getColor() {
        return this.t0;
    }

    @Override
    public float getMaxScale() {
        return 1.5f;
    }

    public int getNextType() {
        int i = this.u0 + 1;
        if (i == 4) {
            return !this.v0 ? 1 : 0;
        }
        return i;
    }

    @Override
    public i89 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (gl.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float scale2 = getScale();
        float M2 = (gl.M(64.0f) / scaleX) + (scale2 * getMeasuredHeight());
        float e = ck9.e(M, 2.0f, getPositionX(), scaleX);
        return new i89(e, ck9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override
    public float getStickyPaddingBottom() {
        return this.s0.h;
    }

    @Override
    public float getStickyPaddingLeft() {
        return this.s0.f;
    }

    @Override
    public float getStickyPaddingRight() {
        return this.s0.f;
    }

    @Override
    public float getStickyPaddingTop() {
        return this.s0.h;
    }

    public int getType() {
        return this.u0;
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
        this.v0 = true;
        this.t0 = i;
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setType(int i) {
        this.u0 = i;
        this.s0.c(i, this.t0);
    }
}
