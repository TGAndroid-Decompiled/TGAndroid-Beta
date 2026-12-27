package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class a5b extends z4b {
    public final w4b H;
    public final pi0 I;
    public float J;
    public float K;
    public float L;
    public View M;
    public boolean N;

    public a5b(w4b w4bVar, wi0 wi0Var, krd krdVar, pi0 pi0Var) {
        super(w4bVar, wi0Var, krdVar);
        this.H = w4bVar;
        this.I = pi0Var;
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        float height;
        float width = this.M.getWidth() / 2.0f;
        float M = an.M(40.0f) / 2.0f;
        if (this.N) {
            height = 0.0f;
        } else {
            height = this.M.getHeight() - an.M(40.0f);
        }
        rectF.set(width - M, height, width + M, an.M(40.0f) + height);
        return true;
    }

    @Override
    public final int getMenuExtraBelow() {
        return -an.M(46.0f);
    }

    @Override
    public final int getMenuLiftedClipTop() {
        return ((pxe) this.I.b).Q0().intValue();
    }

    @Override
    public final View getMenuLiftedView() {
        return this.M;
    }

    @Override
    public final int getMenuShiftY() {
        return an.M(46.0f);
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
