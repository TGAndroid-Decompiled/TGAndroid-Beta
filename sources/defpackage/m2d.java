package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;
public final class m2d extends p54 {
    public final sg6 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public final j2d w0;

    public m2d(Context context, PointF pointF, int i, j2d j2dVar, float f, int i2) {
        super(context, pointF);
        sg6 sg6Var = new sg6(context, f);
        this.s0 = sg6Var;
        sg6Var.setMaxWidth(i2);
        sg6Var.e(0, this.u0);
        this.w0 = j2dVar;
        String str = j2dVar.c;
        String a = j2dVar.a();
        sg6Var.d(i, str);
        sg6Var.setText(a);
        m();
        addView(sg6Var, uxe.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override
    public final o54 a() {
        return new l2d(this, getContext());
    }

    public int getColor() {
        return this.u0;
    }

    @Override
    public float getMaxScale() {
        return 1.5f;
    }

    @Override
    public qa9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (gl.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float scale2 = getScale();
        float M2 = (gl.M(64.0f) / scaleX) + (scale2 * getMeasuredHeight());
        float e = mm9.e(M, 2.0f, getPositionX(), scaleX);
        return new qa9(e, mm9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override
    public float getStickyPaddingBottom() {
        return this.s0.K;
    }

    @Override
    public float getStickyPaddingLeft() {
        return this.s0.J;
    }

    @Override
    public float getStickyPaddingRight() {
        return this.s0.J;
    }

    @Override
    public float getStickyPaddingTop() {
        return this.s0.K;
    }

    public int getType() {
        return this.v0;
    }

    public int getTypesCount() {
        return this.s0.getTypesCount() - (!this.t0 ? 1 : 0);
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
        this.t0 = true;
        this.u0 = i;
    }

    @Override
    public void setIsVideo(boolean z) {
        this.s0.setIsVideo(true);
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setType(int i) {
        this.v0 = i;
        this.s0.e(i, this.u0);
    }
}
