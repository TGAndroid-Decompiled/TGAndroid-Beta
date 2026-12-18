package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;
public final class iid extends ca4 {
    public final mp6 v0;
    public boolean w0;
    public int x0;
    public int y0;
    public final fid z0;

    public iid(Context context, PointF pointF, int i, fid fidVar, float f, int i2) {
        super(context, pointF);
        mp6 mp6Var = new mp6(context, f);
        this.v0 = mp6Var;
        mp6Var.setMaxWidth(i2);
        mp6Var.e(0, this.x0);
        this.z0 = fidVar;
        String str = fidVar.c;
        String a = fidVar.a();
        mp6Var.d(i, str);
        mp6Var.setText(a);
        m();
        addView(mp6Var, zdf.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override
    public final ba4 a() {
        return new hid(this, getContext());
    }

    public int getColor() {
        return this.x0;
    }

    @Override
    public float getMaxScale() {
        return 1.5f;
    }

    @Override
    public yl9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (cm.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float scale2 = getScale();
        float M2 = (cm.M(64.0f) / scaleX) + (scale2 * getMeasuredHeight());
        float v = le9.v(M, 2.0f, getPositionX(), scaleX);
        return new yl9(v, le9.v(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + v) - v, M2 * scaleX);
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
