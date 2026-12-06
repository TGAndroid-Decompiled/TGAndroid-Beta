package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class qb9 extends gf0 {
    public boolean H;
    public jm I;
    public lm J;
    public boolean K;
    public final sb9 L;

    public qb9(sb9 sb9Var, Context context) {
        super(context);
        this.L = sb9Var;
        getImageReceiver().T(3);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        jm jmVar = this.I;
        if (jmVar != null) {
            jmVar.b(this);
        }
        lm lmVar = this.J;
        if (lmVar != null) {
            lmVar.f(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        jm jmVar = this.I;
        if (jmVar != null) {
            jmVar.o(this);
        }
        lm lmVar = this.J;
        if (lmVar != null) {
            lmVar.d(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        jm jmVar = this.I;
        if (jmVar != null) {
            jmVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.I.setAlpha(255);
            this.I.draw(canvas);
            this.H = true;
            return;
        }
        lm lmVar = this.J;
        if (lmVar != null) {
            lmVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.J.b(canvas);
            this.H = true;
            return;
        }
        if (getImageReceiver().y() != null && getImageReceiver().y().l0) {
            this.H = true;
        }
        if (!this.H && getImageReceiver().y() != null && !getImageReceiver().y().l0) {
            sb9 sb9Var = this.L;
            if (sb9Var.a == 2 && !sb9Var.z) {
                getImageReceiver().y().J(getImageReceiver().y().e[0] - 1, false, false);
            } else {
                getImageReceiver().y().J(0, false, false);
                getImageReceiver().y().start();
            }
        }
        super.onDraw(canvas);
    }
}
