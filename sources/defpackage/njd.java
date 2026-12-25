package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;
public final class njd extends hb4 {
    public final sq6 v0;
    public boolean w0;
    public int x0;
    public int y0;
    public final kjd z0;

    public njd(Context context, PointF pointF, int i, kjd kjdVar, float f, int i2) {
        super(context, pointF);
        sq6 sq6Var = new sq6(context, f);
        this.v0 = sq6Var;
        sq6Var.setMaxWidth(i2);
        sq6Var.e(0, this.x0);
        this.z0 = kjdVar;
        String str = kjdVar.c;
        String a = kjdVar.a();
        sq6Var.d(i, str);
        sq6Var.setText(a);
        m();
        addView(sq6Var, eff.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override
    public final gb4 a() {
        return new mjd(this, getContext());
    }

    public int getColor() {
        return this.x0;
    }

    @Override
    public float getMaxScale() {
        return 1.5f;
    }

    @Override
    public sm9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (cn.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float scale2 = getScale();
        float M2 = (cn.M(64.0f) / scaleX) + (scale2 * getMeasuredHeight());
        float u = hd9.u(M, 2.0f, getPositionX(), scaleX);
        return new sm9(u, hd9.u(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + u) - u, M2 * scaleX);
    }

    @Override
    public float getStickyPaddingBottom() {
        return this.v0.N;
    }

    @Override
    public float getStickyPaddingLeft() {
        return this.v0.M;
    }

    @Override
    public float getStickyPaddingRight() {
        return this.v0.M;
    }

    @Override
    public float getStickyPaddingTop() {
        return this.v0.N;
    }

    public int getType() {
        return this.y0;
    }

    public int getTypesCount() {
        return this.v0.getTypesCount() - (!this.w0 ? 1 : 0);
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
        this.w0 = true;
        this.x0 = i;
    }

    @Override
    public void setIsVideo(boolean z) {
        this.v0.setIsVideo(true);
    }

    public void setMaxWidth(int i) {
        this.v0.setMaxWidth(i);
    }

    public void setType(int i) {
        this.y0 = i;
        this.v0.e(i, this.x0);
    }
}
