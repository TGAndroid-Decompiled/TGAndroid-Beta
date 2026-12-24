package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class jm9 extends yg0 {
    public boolean K;
    public rn L;
    public tn M;
    public boolean N;
    public final lm9 O;

    public jm9(lm9 lm9Var, Context context) {
        super(context);
        this.O = lm9Var;
        getImageReceiver().R(3);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.N = true;
        rn rnVar = this.L;
        if (rnVar != null) {
            rnVar.b(this);
        }
        tn tnVar = this.M;
        if (tnVar != null) {
            tnVar.f(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.N = false;
        rn rnVar = this.L;
        if (rnVar != null) {
            rnVar.o(this);
        }
        tn tnVar = this.M;
        if (tnVar != null) {
            tnVar.d(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        rn rnVar = this.L;
        if (rnVar != null) {
            rnVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.L.setAlpha(255);
            this.L.draw(canvas);
            this.K = true;
            return;
        }
        tn tnVar = this.M;
        if (tnVar != null) {
            tnVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.M.b(canvas);
            this.K = true;
            return;
        }
        if (getImageReceiver().x() != null && getImageReceiver().x().m0) {
            this.K = true;
        }
        if (!this.K && getImageReceiver().x() != null && !getImageReceiver().x().m0) {
            lm9 lm9Var = this.O;
            if (lm9Var.a == 2 && !lm9Var.z) {
                getImageReceiver().x().J(getImageReceiver().x().e[0] - 1, false, false);
            } else {
                getImageReceiver().x().J(0, false, false);
                getImageReceiver().x().start();
            }
        }
        super.onDraw(canvas);
    }
}
