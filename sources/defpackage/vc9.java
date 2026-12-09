package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class vc9 extends lf0 {
    public boolean H;
    public qm I;
    public sm J;
    public boolean K;
    public final xc9 L;

    public vc9(xc9 xc9Var, Context context) {
        super(context);
        this.L = xc9Var;
        getImageReceiver().T(3);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        qm qmVar = this.I;
        if (qmVar != null) {
            qmVar.b(this);
        }
        sm smVar = this.J;
        if (smVar != null) {
            smVar.f(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        qm qmVar = this.I;
        if (qmVar != null) {
            qmVar.o(this);
        }
        sm smVar = this.J;
        if (smVar != null) {
            smVar.d(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        qm qmVar = this.I;
        if (qmVar != null) {
            qmVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.I.setAlpha(255);
            this.I.draw(canvas);
            this.H = true;
            return;
        }
        sm smVar = this.J;
        if (smVar != null) {
            smVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.J.b(canvas);
            this.H = true;
            return;
        }
        if (getImageReceiver().y() != null && getImageReceiver().y().l0) {
            this.H = true;
        }
        if (!this.H && getImageReceiver().y() != null && !getImageReceiver().y().l0) {
            xc9 xc9Var = this.L;
            if (xc9Var.a == 2 && !xc9Var.z) {
                getImageReceiver().y().J(getImageReceiver().y().e[0] - 1, false, false);
            } else {
                getImageReceiver().y().J(0, false, false);
                getImageReceiver().y().start();
            }
        }
        super.onDraw(canvas);
    }
}
