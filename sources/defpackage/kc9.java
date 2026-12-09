package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;
public final class kc9 extends lf0 {
    public final byte H;
    public final lc9 I;

    public kc9(lc9 lc9Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = lc9Var;
    }

    @Override
    public final ImageReceiver d() {
        switch (this.H) {
            case 0:
                return new jc9(this, (byte) 0);
            case 1:
                return new jc9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                lc9 lc9Var = this.I;
                kc9 kc9Var = lc9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !lc9Var.F) {
                    this.a.y().start();
                }
                if (lc9Var.s && !lc9Var.w && this.a.y() != null && this.a.y().w() && kc9Var.a.y() != null && kc9Var.a.y().q()) {
                    lc9Var.w = true;
                    kc9Var.a.y().J(0, false, true);
                    kc9Var.setVisibility(0);
                    Runnable runnable = lc9Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    bm.f3(new o39(this, (byte) 9));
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
        lc9 lc9Var = this.I;
        switch (b) {
            case 0:
                nc9 nc9Var = lc9Var.Q;
                if (!eo5.c(this, nc9Var)) {
                    super.invalidate();
                    nc9Var.invalidate();
                    return;
                }
                return;
            case 1:
                if (!eo5.c(this)) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                lc9Var.Q.invalidate();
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
                qm qmVar = this.e;
                if (qmVar != null) {
                    imageReceiver = qmVar.k;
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
                if (eo5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 1:
                if (eo5.c(this)) {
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
                nc9 nc9Var = this.I.Q;
                if (eo5.c(this, nc9Var)) {
                    return;
                }
                super.invalidate(rect);
                nc9Var.invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }
}
