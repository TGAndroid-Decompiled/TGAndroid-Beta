package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;
public final class ek9 extends xf0 {
    public final byte K;
    public final fk9 L;

    public ek9(fk9 fk9Var, Context context, byte b) {
        super(context);
        this.K = b;
        this.L = fk9Var;
    }

    @Override
    public final ImageReceiver d() {
        switch (this.K) {
            case 0:
                return new dk9(this, (byte) 0);
            case 1:
                return new dk9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.K) {
            case 0:
                fk9 fk9Var = this.L;
                ek9 ek9Var = fk9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.x() != null && !fk9Var.I) {
                    this.a.x().start();
                }
                if (fk9Var.s && !fk9Var.w && this.a.x() != null && this.a.x().w() && ek9Var.a.x() != null && ek9Var.a.x().q()) {
                    fk9Var.w = true;
                    ek9Var.a.x().J(0, false, true);
                    ek9Var.setVisibility(0);
                    Runnable runnable = fk9Var.T.T0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    cm.f3(new bb9(this, (byte) 10));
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
        fk9 fk9Var = this.L;
        switch (b) {
            case 0:
                hk9 hk9Var = fk9Var.T;
                if (!vt5.c(this, hk9Var)) {
                    super.invalidate();
                    hk9Var.invalidate();
                    return;
                }
                return;
            case 1:
                if (!vt5.c(this)) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                fk9Var.T.invalidate();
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
                rm rmVar = this.e;
                if (rmVar != null) {
                    imageReceiver = rmVar.k;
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
                if (vt5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 1:
                if (vt5.c(this)) {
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
                hk9 hk9Var = this.L.T;
                if (vt5.c(this, hk9Var)) {
                    return;
                }
                super.invalidate(rect);
                hk9Var.invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }
}
