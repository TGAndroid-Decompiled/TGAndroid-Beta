package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class pk9 extends xf0 {
    public boolean K;
    public rm L;
    public tm M;
    public boolean N;
    public final rk9 O;

    public pk9(rk9 rk9Var, Context context) {
        super(context);
        this.O = rk9Var;
        getImageReceiver().R(3);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.N = true;
        rm rmVar = this.L;
        if (rmVar != null) {
            rmVar.b(this);
        }
        tm tmVar = this.M;
        if (tmVar != null) {
            tmVar.f(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.N = false;
        rm rmVar = this.L;
        if (rmVar != null) {
            rmVar.o(this);
        }
        tm tmVar = this.M;
        if (tmVar != null) {
            tmVar.d(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        rm rmVar = this.L;
        if (rmVar != null) {
            rmVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.L.setAlpha(255);
            this.L.draw(canvas);
            this.K = true;
            return;
        }
        tm tmVar = this.M;
        if (tmVar != null) {
            tmVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.M.b(canvas);
            this.K = true;
            return;
        }
        if (getImageReceiver().x() != null && getImageReceiver().x().m0) {
            this.K = true;
        }
        if (!this.K && getImageReceiver().x() != null && !getImageReceiver().x().m0) {
            rk9 rk9Var = this.O;
            if (rk9Var.a == 2 && !rk9Var.z) {
                getImageReceiver().x().J(getImageReceiver().x().e[0] - 1, false, false);
            } else {
                getImageReceiver().x().J(0, false, false);
                getImageReceiver().x().start();
            }
        }
        super.onDraw(canvas);
    }
}
