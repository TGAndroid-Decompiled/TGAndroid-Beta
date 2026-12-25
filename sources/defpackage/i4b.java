package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class i4b extends h4b {
    public final e4b H;
    public final si0 I;
    public float J;
    public float K;
    public float L;
    public View M;
    public boolean N;

    public i4b(e4b e4bVar, zi0 zi0Var, z6c z6cVar, si0 si0Var) {
        super(e4bVar, zi0Var, z6cVar);
        this.H = e4bVar;
        this.I = si0Var;
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        float height;
        float width = this.M.getWidth() / 2.0f;
        float M = cn.M(40.0f) / 2.0f;
        if (this.N) {
            height = 0.0f;
        } else {
            height = this.M.getHeight() - cn.M(40.0f);
        }
        rectF.set(width - M, height, width + M, cn.M(40.0f) + height);
        return true;
    }

    @Override
    public final int getMenuExtraBelow() {
        return -cn.M(46.0f);
    }

    @Override
    public final int getMenuLiftedClipTop() {
        return ((ycd) this.I.b).Q0().intValue();
    }

    @Override
    public final View getMenuLiftedView() {
        return this.M;
    }

    @Override
    public final int getMenuShiftY() {
        return cn.M(46.0f);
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
