package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;
public final class fb9 extends gf0 {
    public final byte H;
    public final gb9 I;

    public fb9(gb9 gb9Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = gb9Var;
    }

    @Override
    public final ImageReceiver d() {
        switch (this.H) {
            case 0:
                return new eb9(this, (byte) 0);
            case 1:
                return new eb9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                gb9 gb9Var = this.I;
                fb9 fb9Var = gb9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !gb9Var.F) {
                    this.a.y().start();
                }
                if (gb9Var.s && !gb9Var.w && this.a.y() != null && this.a.y().w() && fb9Var.a.y() != null && fb9Var.a.y().q()) {
                    gb9Var.w = true;
                    fb9Var.a.y().J(0, false, true);
                    fb9Var.setVisibility(0);
                    Runnable runnable = gb9Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    ul.e3(new u79(this, (byte) 4));
                }
                invalidate();
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void invalidate() {
        byte b = this.H;
        gb9 gb9Var = this.I;
        switch (b) {
            case 0:
                ib9 ib9Var = gb9Var.Q;
                if (!an5.c(this, ib9Var)) {
                    super.invalidate();
                    ib9Var.invalidate();
                    return;
                }
                return;
            case 1:
                if (!an5.c(this)) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                gb9Var.Q.invalidate();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver;
        switch (this.H) {
            case 1:
                this.I.a();
                super.onDraw(canvas);
                return;
            case 2:
                jm jmVar = this.e;
                if (jmVar != null) {
                    imageReceiver = jmVar.k;
                } else {
                    imageReceiver = this.a;
                }
                if (imageReceiver != null && imageReceiver.y() != null) {
                    imageReceiver.y().start();
                }
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        switch (this.H) {
            case 0:
                if (an5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 1:
                if (an5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            default:
                super.invalidate(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void invalidate(Rect rect) {
        switch (this.H) {
            case 0:
                ib9 ib9Var = this.I.Q;
                if (an5.c(this, ib9Var)) {
                    return;
                }
                super.invalidate(rect);
                ib9Var.invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }
}
