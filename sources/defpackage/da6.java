package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;
public final class da6 extends p54 {
    public final s96 v0;
    public int w0;
    public int x0;
    public boolean y0;
    public r96 z0;

    public da6(Context context, PointF pointF, int i, r96 r96Var, float f, int i2) {
        super(context, pointF);
        s96 s96Var = new s96(context, f);
        this.v0 = s96Var;
        s96Var.setMaxWidth(i2);
        this.z0 = r96Var;
        s96Var.b(i, r96Var, false);
        m();
        this.x0 = 3;
        s96Var.c(3, this.w0);
        addView(s96Var, g2i.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override
    public final o54 a() {
        return new ca6(this, getContext());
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
    public pa9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (pm.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float scale2 = getScale();
        float M2 = (pm.M(64.0f) / scaleX) + (scale2 * getMeasuredHeight());
        float g = loa.g(M, 2.0f, getPositionX(), scaleX);
        return new pa9(g, loa.g(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + g) - g, M2 * scaleX);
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
