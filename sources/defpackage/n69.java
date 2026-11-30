package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;
public final class n69 extends de0 {
    public final byte H;
    public final o69 I;

    public n69(o69 o69Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = o69Var;
    }

    @Override
    public final ImageReceiver c() {
        switch (this.H) {
            case 0:
                return new m69(this, (byte) 0);
            case 1:
                return new m69(this, (byte) 1);
            default:
                return super.c();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                o69 o69Var = this.I;
                n69 n69Var = o69Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !o69Var.F) {
                    this.a.y().start();
                }
                if (o69Var.s && !o69Var.w && this.a.y() != null && this.a.y().v() && n69Var.a.y() != null && n69Var.a.y().p()) {
                    o69Var.w = true;
                    n69Var.a.y().I(0, false, true);
                    n69Var.setVisibility(0);
                    Runnable runnable = o69Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    gl.d3(new om8(this, (byte) 26));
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
        o69 o69Var = this.I;
        switch (b) {
            case 0:
                q69 q69Var = o69Var.Q;
                if (!qj5.c(this, q69Var)) {
                    super.invalidate();
                    q69Var.invalidate();
                    return;
                }
                return;
            case 1:
                if (!qj5.c(this)) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                o69Var.Q.invalidate();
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
                vl vlVar = this.e;
                if (vlVar != null) {
                    imageReceiver = vlVar.k;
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
                if (qj5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 1:
                if (qj5.c(this)) {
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
                q69 q69Var = this.I.Q;
                if (qj5.c(this, q69Var)) {
                    return;
                }
                super.invalidate(rect);
                q69Var.invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }
}
