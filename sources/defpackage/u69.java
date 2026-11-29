package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;
public final class u69 extends df0 {
    public final byte H;
    public final v69 I;

    public u69(v69 v69Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = v69Var;
    }

    @Override
    public final ImageReceiver c() {
        switch (this.H) {
            case 0:
                return new t69(this, (byte) 0);
            case 1:
                return new t69(this, (byte) 1);
            default:
                return super.c();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                v69 v69Var = this.I;
                u69 u69Var = v69Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !v69Var.F) {
                    this.a.y().start();
                }
                if (v69Var.s && !v69Var.w && this.a.y() != null && this.a.y().v() && u69Var.a.y() != null && u69Var.a.y().p()) {
                    v69Var.w = true;
                    u69Var.a.y().I(0, false, true);
                    u69Var.setVisibility(0);
                    Runnable runnable = v69Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    hm.c3(new aj8(this, (byte) 27));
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
        v69 v69Var = this.I;
        switch (b) {
            case 0:
                x69 x69Var = v69Var.Q;
                if (!lk5.c(this, x69Var)) {
                    super.invalidate();
                    x69Var.invalidate();
                    return;
                }
                return;
            case 1:
                if (!lk5.c(this)) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                v69Var.Q.invalidate();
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
                wm wmVar = this.e;
                if (wmVar != null) {
                    imageReceiver = wmVar.k;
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
                if (lk5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 1:
                if (lk5.c(this)) {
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
                x69 x69Var = this.I.Q;
                if (lk5.c(this, x69Var)) {
                    return;
                }
                super.invalidate(rect);
                x69Var.invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }
}
