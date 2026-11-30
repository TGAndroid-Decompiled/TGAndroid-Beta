package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;
public final class t79 extends de0 {
    public final byte H;
    public final u79 I;

    public t79(u79 u79Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = u79Var;
    }

    @Override
    public final ImageReceiver c() {
        switch (this.H) {
            case 0:
                return new s79(this, (byte) 0);
            case 1:
                return new s79(this, (byte) 1);
            default:
                return super.c();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                u79 u79Var = this.I;
                t79 t79Var = u79Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !u79Var.F) {
                    this.a.y().start();
                }
                if (u79Var.s && !u79Var.w && this.a.y() != null && this.a.y().v() && t79Var.a.y() != null && t79Var.a.y().p()) {
                    u79Var.w = true;
                    t79Var.a.y().I(0, false, true);
                    t79Var.setVisibility(0);
                    Runnable runnable = u79Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    hl.d3(new hk8(this, (byte) 26));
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
        u79 u79Var = this.I;
        switch (b) {
            case 0:
                w79 w79Var = u79Var.Q;
                if (!uk5.c(this, w79Var)) {
                    super.invalidate();
                    w79Var.invalidate();
                    return;
                }
                return;
            case 1:
                if (!uk5.c(this)) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                u79Var.Q.invalidate();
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
                wl wlVar = this.e;
                if (wlVar != null) {
                    imageReceiver = wlVar.k;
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
                if (uk5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 1:
                if (uk5.c(this)) {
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
                w79 w79Var = this.I.Q;
                if (uk5.c(this, w79Var)) {
                    return;
                }
                super.invalidate(rect);
                w79Var.invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }
}
