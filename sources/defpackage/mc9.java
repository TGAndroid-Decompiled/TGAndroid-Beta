package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class mc9 extends lf0 {
    public boolean H;
    public pm I;
    public rm J;
    public boolean K;
    public final oc9 L;

    public mc9(oc9 oc9Var, Context context) {
        super(context);
        this.L = oc9Var;
        getImageReceiver().T(3);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        pm pmVar = this.I;
        if (pmVar != null) {
            pmVar.b(this);
        }
        rm rmVar = this.J;
        if (rmVar != null) {
            rmVar.f(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        pm pmVar = this.I;
        if (pmVar != null) {
            pmVar.o(this);
        }
        rm rmVar = this.J;
        if (rmVar != null) {
            rmVar.d(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        pm pmVar = this.I;
        if (pmVar != null) {
            pmVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.I.setAlpha(255);
            this.I.draw(canvas);
            this.H = true;
            return;
        }
        rm rmVar = this.J;
        if (rmVar != null) {
            rmVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.J.b(canvas);
            this.H = true;
            return;
        }
        if (getImageReceiver().y() != null && getImageReceiver().y().l0) {
            this.H = true;
        }
        if (!this.H && getImageReceiver().y() != null && !getImageReceiver().y().l0) {
            oc9 oc9Var = this.L;
            if (oc9Var.a == 2 && !oc9Var.z) {
                getImageReceiver().y().J(getImageReceiver().y().e[0] - 1, false, false);
            } else {
                getImageReceiver().y().J(0, false, false);
                getImageReceiver().y().start();
            }
        }
        super.onDraw(canvas);
    }
}
