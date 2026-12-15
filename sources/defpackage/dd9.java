package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;
public final class dd9 extends mf0 {
    public final byte H;
    public final ed9 I;

    public dd9(ed9 ed9Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = ed9Var;
    }

    @Override
    public final ImageReceiver d() {
        switch (this.H) {
            case 0:
                return new cd9(this, (byte) 0);
            case 1:
                return new cd9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                ed9 ed9Var = this.I;
                dd9 dd9Var = ed9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !ed9Var.F) {
                    this.a.y().start();
                }
                if (ed9Var.s && !ed9Var.w && this.a.y() != null && this.a.y().w() && dd9Var.a.y() != null && dd9Var.a.y().q()) {
                    ed9Var.w = true;
                    dd9Var.a.y().J(0, false, true);
                    dd9Var.setVisibility(0);
                    Runnable runnable = ed9Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    bm.f3(new f49(this, (byte) 9));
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
        ed9 ed9Var = this.I;
        switch (b) {
            case 0:
                gd9 gd9Var = ed9Var.Q;
                if (!yo5.c(this, gd9Var)) {
                    super.invalidate();
                    gd9Var.invalidate();
                    return;
                }
                return;
            case 1:
                if (!yo5.c(this)) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                ed9Var.Q.invalidate();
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
                if (yo5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 1:
                if (yo5.c(this)) {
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
                gd9 gd9Var = this.I.Q;
                if (yo5.c(this, gd9Var)) {
                    return;
                }
                super.invalidate(rect);
                gd9Var.invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }
}
