package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;
public final class ke9 extends cg0 {
    public final byte K;
    public final le9 L;

    public ke9(le9 le9Var, Context context, byte b) {
        super(context);
        this.K = b;
        this.L = le9Var;
    }

    @Override
    public final ImageReceiver d() {
        switch (this.K) {
            case 0:
                return new je9(this, (byte) 0);
            case 1:
                return new je9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.K) {
            case 0:
                le9 le9Var = this.L;
                ke9 ke9Var = le9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.x() != null && !le9Var.I) {
                    this.a.x().start();
                }
                if (le9Var.s && !le9Var.w && this.a.x() != null && this.a.x().w() && ke9Var.a.x() != null && ke9Var.a.x().q()) {
                    le9Var.w = true;
                    ke9Var.a.x().J(0, false, true);
                    ke9Var.setVisibility(0);
                    Runnable runnable = le9Var.T.T0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    nm.h3(new gz8(this, (byte) 20));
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
        le9 le9Var = this.L;
        switch (b) {
            case 0:
                ne9 ne9Var = le9Var.T;
                if (!gp5.c(this, ne9Var)) {
                    super.invalidate();
                    ne9Var.invalidate();
                    return;
                }
                return;
            case 1:
                if (!gp5.c(this)) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                le9Var.T.invalidate();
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
                if (gp5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 1:
                if (gp5.c(this)) {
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
                ne9 ne9Var = this.L.T;
                if (gp5.c(this, ne9Var)) {
                    return;
                }
                super.invalidate(rect);
                ne9Var.invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }
}
