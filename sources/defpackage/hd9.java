package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;
public final class hd9 extends mf0 {
    public final byte H;
    public final id9 I;

    public hd9(id9 id9Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = id9Var;
    }

    @Override
    public final ImageReceiver d() {
        switch (this.H) {
            case 0:
                return new gd9(this, (byte) 0);
            case 1:
                return new gd9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                id9 id9Var = this.I;
                hd9 hd9Var = id9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !id9Var.F) {
                    this.a.y().start();
                }
                if (id9Var.s && !id9Var.w && this.a.y() != null && this.a.y().w() && hd9Var.a.y() != null && hd9Var.a.y().q()) {
                    id9Var.w = true;
                    hd9Var.a.y().J(0, false, true);
                    hd9Var.setVisibility(0);
                    Runnable runnable = id9Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    bm.f3(new j49(this, (byte) 9));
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
        id9 id9Var = this.I;
        switch (b) {
            case 0:
                kd9 kd9Var = id9Var.Q;
                if (!bp5.c(this, kd9Var)) {
                    super.invalidate();
                    kd9Var.invalidate();
                    return;
                }
                return;
            case 1:
                if (!bp5.c(this)) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                id9Var.Q.invalidate();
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
                if (bp5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 1:
                if (bp5.c(this)) {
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
                kd9 kd9Var = this.I.Q;
                if (bp5.c(this, kd9Var)) {
                    return;
                }
                super.invalidate(rect);
                kd9Var.invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }
}
