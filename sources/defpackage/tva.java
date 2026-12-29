package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class tva extends sva {
    public final pva H;
    public final wh0 I;
    public float J;
    public float K;
    public float L;
    public View M;
    public boolean N;

    public tva(pva pvaVar, di0 di0Var, ule uleVar, wh0 wh0Var) {
        super(pvaVar, di0Var, uleVar);
        this.H = pvaVar;
        this.I = wh0Var;
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        float height;
        float width = this.M.getWidth() / 2.0f;
        float M = nm.M(40.0f) / 2.0f;
        if (this.N) {
            height = 0.0f;
        } else {
            height = this.M.getHeight() - nm.M(40.0f);
        }
        rectF.set(width - M, height, width + M, nm.M(40.0f) + height);
        return true;
    }

    @Override
    public final int getMenuExtraBelow() {
        return -nm.M(46.0f);
    }

    @Override
    public final int getMenuLiftedClipTop() {
        return ((wrf) this.I.b).Q0().intValue();
    }

    @Override
    public final View getMenuLiftedView() {
        return this.M;
    }

    @Override
    public final int getMenuShiftY() {
        return nm.M(46.0f);
    }

    @Override
    public final View getMenuView() {
        return null;
    }

    @Override
    public final float j(RectF rectF) {
        rectF.set(this.J, this.K, this.M.getWidth() - this.J, this.M.getHeight() - this.K);
        return this.L;
    }

    @Override
    public final boolean k() {
        return this.N;
    }

    @Override
    public final void e(View view, boolean z) {
    }
}
