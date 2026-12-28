package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;
public final class sc9 extends cg0 {
    public final byte K;
    public final tc9 L;

    public sc9(tc9 tc9Var, Context context, byte b) {
        super(context);
        this.K = b;
        this.L = tc9Var;
    }

    @Override
    public final ImageReceiver d() {
        switch (this.K) {
            case 0:
                return new rc9(this, (byte) 0);
            case 1:
                return new rc9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.K) {
            case 0:
                tc9 tc9Var = this.L;
                sc9 sc9Var = tc9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.x() != null && !tc9Var.I) {
                    this.a.x().start();
                }
                if (tc9Var.s && !tc9Var.w && this.a.x() != null && this.a.x().w() && sc9Var.a.x() != null && sc9Var.a.x().q()) {
                    tc9Var.w = true;
                    sc9Var.a.x().J(0, false, true);
                    sc9Var.setVisibility(0);
                    Runnable runnable = tc9Var.T.T0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    nm.h3(new qy8(this, (byte) 18));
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
        byte b = this.K;
        tc9 tc9Var = this.L;
        switch (b) {
            case 0:
                vc9 vc9Var = tc9Var.T;
                if (!ep5.c(this, vc9Var)) {
                    super.invalidate();
                    vc9Var.invalidate();
                    return;
                }
                return;
            case 1:
                if (!ep5.c(this)) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                tc9Var.T.invalidate();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver;
        switch (this.K) {
            case 1:
                this.L.a();
                super.onDraw(canvas);
                return;
            case 2:
                cn cnVar = this.e;
                if (cnVar != null) {
                    imageReceiver = cnVar.k;
                } else {
                    imageReceiver = this.a;
                }
                if (imageReceiver != null && imageReceiver.x() != null) {
                    imageReceiver.x().start();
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
        switch (this.K) {
            case 0:
                if (ep5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 1:
                if (ep5.c(this)) {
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
        switch (this.K) {
            case 0:
                vc9 vc9Var = this.L.T;
                if (ep5.c(this, vc9Var)) {
                    return;
                }
                super.invalidate(rect);
                vc9Var.invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }
}
