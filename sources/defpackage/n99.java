package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;
public final class n99 extends af0 {
    public final byte H;
    public final o99 I;

    public n99(o99 o99Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = o99Var;
    }

    @Override
    public final ImageReceiver c() {
        switch (this.H) {
            case 0:
                return new m99(this, (byte) 0);
            case 1:
                return new m99(this, (byte) 1);
            default:
                return super.c();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                o99 o99Var = this.I;
                n99 n99Var = o99Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !o99Var.F) {
                    this.a.y().start();
                }
                if (o99Var.s && !o99Var.w && this.a.y() != null && this.a.y().w() && n99Var.a.y() != null && n99Var.a.y().q()) {
                    o99Var.w = true;
                    n99Var.a.y().J(0, false, true);
                    n99Var.setVisibility(0);
                    Runnable runnable = o99Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    ol.d3(new qj8(this, (byte) 29));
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
        o99 o99Var = this.I;
        switch (b) {
            case 0:
                q99 q99Var = o99Var.Q;
                if (!lm5.c(this, q99Var)) {
                    super.invalidate();
                    q99Var.invalidate();
                    return;
                }
                return;
            case 1:
                if (!lm5.c(this)) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                o99Var.Q.invalidate();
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
                dm dmVar = this.e;
                if (dmVar != null) {
                    imageReceiver = dmVar.k;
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
                if (lm5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 1:
                if (lm5.c(this)) {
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
                q99 q99Var = this.I.Q;
                if (lm5.c(this, q99Var)) {
                    return;
                }
                super.invalidate(rect);
                q99Var.invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }
}
