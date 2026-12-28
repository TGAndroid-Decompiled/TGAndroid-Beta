package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;
public final class nd6 extends n74 {
    public final cd6 v0;
    public int w0;
    public int x0;
    public boolean y0;
    public bd6 z0;

    public nd6(Context context, PointF pointF, int i, bd6 bd6Var, float f, int i2) {
        super(context, pointF);
        cd6 cd6Var = new cd6(context, f);
        this.v0 = cd6Var;
        cd6Var.setMaxWidth(i2);
        this.z0 = bd6Var;
        cd6Var.b(i, bd6Var, false);
        m();
        this.x0 = 3;
        cd6Var.c(3, this.w0);
        addView(cd6Var, nqh.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override
    public final m74 a() {
        return new md6(this, getContext());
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
    public ie9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (nm.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float scale2 = getScale();
        float M2 = (nm.M(64.0f) / scaleX) + (scale2 * getMeasuredHeight());
        float u = g59.u(M, 2.0f, getPositionX(), scaleX);
        return new ie9(u, g59.u(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + u) - u, M2 * scaleX);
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
