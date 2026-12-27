package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class dm9 extends vg0 {
    public boolean K;
    public pn L;
    public rn M;
    public boolean N;
    public final fm9 O;

    public dm9(fm9 fm9Var, Context context) {
        super(context);
        this.O = fm9Var;
        getImageReceiver().R(3);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.N = true;
        pn pnVar = this.L;
        if (pnVar != null) {
            pnVar.b(this);
        }
        rn rnVar = this.M;
        if (rnVar != null) {
            rnVar.f(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.N = false;
        pn pnVar = this.L;
        if (pnVar != null) {
            pnVar.o(this);
        }
        rn rnVar = this.M;
        if (rnVar != null) {
            rnVar.d(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        pn pnVar = this.L;
        if (pnVar != null) {
            pnVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.L.setAlpha(255);
            this.L.draw(canvas);
            this.K = true;
            return;
        }
        rn rnVar = this.M;
        if (rnVar != null) {
            rnVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.M.b(canvas);
            this.K = true;
            return;
        }
        if (getImageReceiver().x() != null && getImageReceiver().x().m0) {
            this.K = true;
        }
        if (!this.K && getImageReceiver().x() != null && !getImageReceiver().x().m0) {
            fm9 fm9Var = this.O;
            if (fm9Var.a == 2 && !fm9Var.z) {
                getImageReceiver().x().J(getImageReceiver().x().e[0] - 1, false, false);
            } else {
                getImageReceiver().x().J(0, false, false);
                getImageReceiver().x().start();
            }
        }
        super.onDraw(canvas);
    }
}
