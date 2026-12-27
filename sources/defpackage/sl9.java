package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;
public final class sl9 extends vg0 {
    public final byte K;
    public final tl9 L;

    public sl9(tl9 tl9Var, Context context, byte b) {
        super(context);
        this.K = b;
        this.L = tl9Var;
    }

    @Override
    public final ImageReceiver d() {
        switch (this.K) {
            case 0:
                return new rl9(this, (byte) 0);
            case 1:
                return new rl9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.K) {
            case 0:
                tl9 tl9Var = this.L;
                sl9 sl9Var = tl9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.x() != null && !tl9Var.I) {
                    this.a.x().start();
                }
                if (tl9Var.s && !tl9Var.w && this.a.x() != null && this.a.x().w() && sl9Var.a.x() != null && sl9Var.a.x().q()) {
                    tl9Var.w = true;
                    sl9Var.a.x().J(0, false, true);
                    sl9Var.setVisibility(0);
                    Runnable runnable = tl9Var.T.T0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    an.h3(new d99(this, (byte) 15));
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
        tl9 tl9Var = this.L;
        switch (b) {
            case 0:
                vl9 vl9Var = tl9Var.T;
                if (!tu5.c(this, vl9Var)) {
                    super.invalidate();
                    vl9Var.invalidate();
                    return;
                }
                return;
            case 1:
                if (!tu5.c(this)) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                tl9Var.T.invalidate();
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
                pn pnVar = this.e;
                if (pnVar != null) {
                    imageReceiver = pnVar.k;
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
                if (tu5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 1:
                if (tu5.c(this)) {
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
                vl9 vl9Var = this.L.T;
                if (tu5.c(this, vl9Var)) {
                    return;
                }
                super.invalidate(rect);
                vl9Var.invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }
}
