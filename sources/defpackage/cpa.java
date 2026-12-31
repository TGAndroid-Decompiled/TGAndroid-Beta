package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class cpa extends bpa {
    public final yoa H;
    public final qh0 I;
    public float J;
    public float K;
    public float L;
    public View M;
    public boolean N;

    public cpa(yoa yoaVar, xh0 xh0Var, wue wueVar, qh0 qh0Var) {
        super(yoaVar, xh0Var, wueVar);
        this.H = yoaVar;
        this.I = qh0Var;
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        float height;
        float width = this.M.getWidth() / 2.0f;
        float M = pm.M(40.0f) / 2.0f;
        if (this.N) {
            height = 0.0f;
        } else {
            height = this.M.getHeight() - pm.M(40.0f);
        }
        rectF.set(width - M, height, width + M, pm.M(40.0f) + height);
        return true;
    }

    @Override
    public final int getMenuExtraBelow() {
        return -pm.M(46.0f);
    }

    @Override
    public final int getMenuLiftedClipTop() {
        return ((wzf) this.I.b).Q0().intValue();
    }

    @Override
    public final View getMenuLiftedView() {
        return this.M;
    }

    @Override
    public final int getMenuShiftY() {
        return pm.M(46.0f);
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
