package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class aa9 extends bf0 {
    public boolean H;
    public em I;
    public gm J;
    public boolean K;
    public final ca9 L;

    public aa9(ca9 ca9Var, Context context) {
        super(context);
        this.L = ca9Var;
        getImageReceiver().T(3);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        em emVar = this.I;
        if (emVar != null) {
            emVar.b(this);
        }
        gm gmVar = this.J;
        if (gmVar != null) {
            gmVar.f(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        em emVar = this.I;
        if (emVar != null) {
            emVar.o(this);
        }
        gm gmVar = this.J;
        if (gmVar != null) {
            gmVar.d(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        em emVar = this.I;
        if (emVar != null) {
            emVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.I.setAlpha(255);
            this.I.draw(canvas);
            this.H = true;
            return;
        }
        gm gmVar = this.J;
        if (gmVar != null) {
            gmVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.J.b(canvas);
            this.H = true;
            return;
        }
        if (getImageReceiver().y() != null && getImageReceiver().y().l0) {
            this.H = true;
        }
        if (!this.H && getImageReceiver().y() != null && !getImageReceiver().y().l0) {
            ca9 ca9Var = this.L;
            if (ca9Var.a == 2 && !ca9Var.z) {
                getImageReceiver().y().J(getImageReceiver().y().e[0] - 1, false, false);
            } else {
                getImageReceiver().y().J(0, false, false);
                getImageReceiver().y().start();
            }
        }
        super.onDraw(canvas);
    }
}
