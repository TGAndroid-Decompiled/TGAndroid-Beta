package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;
public final class p99 extends bf0 {
    public final byte H;
    public final q99 I;

    public p99(q99 q99Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = q99Var;
    }

    @Override
    public final ImageReceiver c() {
        switch (this.H) {
            case 0:
                return new o99(this, (byte) 0);
            case 1:
                return new o99(this, (byte) 1);
            default:
                return super.c();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                q99 q99Var = this.I;
                p99 p99Var = q99Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !q99Var.F) {
                    this.a.y().start();
                }
                if (q99Var.s && !q99Var.w && this.a.y() != null && this.a.y().w() && p99Var.a.y() != null && p99Var.a.y().q()) {
                    q99Var.w = true;
                    p99Var.a.y().J(0, false, true);
                    p99Var.setVisibility(0);
                    Runnable runnable = q99Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    pl.e3(new n99(this, (byte) 0));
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
        q99 q99Var = this.I;
        switch (b) {
            case 0:
                s99 s99Var = q99Var.Q;
                if (!nm5.c(this, s99Var)) {
                    super.invalidate();
                    s99Var.invalidate();
                    return;
                }
                return;
            case 1:
                if (!nm5.c(this)) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                q99Var.Q.invalidate();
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
                em emVar = this.e;
                if (emVar != null) {
                    imageReceiver = emVar.k;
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
                if (nm5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 1:
                if (nm5.c(this)) {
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
                s99 s99Var = this.I.Q;
                if (nm5.c(this, s99Var)) {
                    return;
                }
                super.invalidate(rect);
                s99Var.invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }
}
