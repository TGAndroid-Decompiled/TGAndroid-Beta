package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;
public final class gd9 extends mf0 {
    public final byte H;
    public final hd9 I;

    public gd9(hd9 hd9Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = hd9Var;
    }

    @Override
    public final ImageReceiver d() {
        switch (this.H) {
            case 0:
                return new fd9(this, (byte) 0);
            case 1:
                return new fd9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                hd9 hd9Var = this.I;
                gd9 gd9Var = hd9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !hd9Var.F) {
                    this.a.y().start();
                }
                if (hd9Var.s && !hd9Var.w && this.a.y() != null && this.a.y().w() && gd9Var.a.y() != null && gd9Var.a.y().q()) {
                    hd9Var.w = true;
                    gd9Var.a.y().J(0, false, true);
                    gd9Var.setVisibility(0);
                    Runnable runnable = hd9Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    bm.f3(new i49(this, (byte) 9));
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
        hd9 hd9Var = this.I;
        switch (b) {
            case 0:
                jd9 jd9Var = hd9Var.Q;
                if (!ap5.c(this, jd9Var)) {
                    super.invalidate();
                    jd9Var.invalidate();
                    return;
                }
                return;
            case 1:
                if (!ap5.c(this)) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                hd9Var.Q.invalidate();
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
                if (ap5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 1:
                if (ap5.c(this)) {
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
                jd9 jd9Var = this.I.Q;
                if (ap5.c(this, jd9Var)) {
                    return;
                }
                super.invalidate(rect);
                jd9Var.invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }
}
