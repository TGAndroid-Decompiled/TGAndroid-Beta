package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class f79 extends df0 {
    public boolean H;
    public wm I;
    public ym J;
    public boolean K;
    public final h79 L;

    public f79(h79 h79Var, Context context) {
        super(context);
        this.L = h79Var;
        getImageReceiver().T(3);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        wm wmVar = this.I;
        if (wmVar != null) {
            wmVar.b(this);
        }
        ym ymVar = this.J;
        if (ymVar != null) {
            ymVar.f(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        wm wmVar = this.I;
        if (wmVar != null) {
            wmVar.o(this);
        }
        ym ymVar = this.J;
        if (ymVar != null) {
            ymVar.d(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        wm wmVar = this.I;
        if (wmVar != null) {
            wmVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.I.setAlpha(255);
            this.I.draw(canvas);
            this.H = true;
            return;
        }
        ym ymVar = this.J;
        if (ymVar != null) {
            ymVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.J.b(canvas);
            this.H = true;
            return;
        }
        if (getImageReceiver().y() != null && getImageReceiver().y().l0) {
            this.H = true;
        }
        if (!this.H && getImageReceiver().y() != null && !getImageReceiver().y().l0) {
            h79 h79Var = this.L;
            if (h79Var.a == 2 && !h79Var.z) {
                getImageReceiver().y().I(getImageReceiver().y().e[0] - 1, false, false);
            } else {
                getImageReceiver().y().I(0, false, false);
                getImageReceiver().y().start();
            }
        }
        super.onDraw(canvas);
    }
}
