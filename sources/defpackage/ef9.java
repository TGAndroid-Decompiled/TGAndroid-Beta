package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;
public final class ef9 extends mf0 {
    public final byte H;
    public final ff9 I;

    public ef9(ff9 ff9Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = ff9Var;
    }

    @Override
    public final ImageReceiver d() {
        switch (this.H) {
            case 0:
                return new df9(this, (byte) 0);
            case 1:
                return new df9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                ff9 ff9Var = this.I;
                ef9 ef9Var = ff9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.x() != null && !ff9Var.F) {
                    this.a.x().start();
                }
                if (ff9Var.s && !ff9Var.w && this.a.x() != null && this.a.x().w() && ef9Var.a.x() != null && ef9Var.a.x().q()) {
                    ff9Var.w = true;
                    ef9Var.a.x().J(0, false, true);
                    ef9Var.setVisibility(0);
                    Runnable runnable = ff9Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    bm.g3(new j69(this, (byte) 8));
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
        ff9 ff9Var = this.I;
        switch (b) {
            case 0:
                hf9 hf9Var = ff9Var.Q;
                if (!op5.c(this, hf9Var)) {
                    super.invalidate();
                    hf9Var.invalidate();
                    return;
                }
                return;
            case 1:
                if (!op5.c(this)) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                ff9Var.Q.invalidate();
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
        switch (this.H) {
            case 0:
                if (op5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 1:
                if (op5.c(this)) {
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
                hf9 hf9Var = this.I.Q;
                if (op5.c(this, hf9Var)) {
                    return;
                }
                super.invalidate(rect);
                hf9Var.invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }
}
