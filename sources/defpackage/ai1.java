package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public abstract class ai1 extends l4b {
    public final ci1 a0;

    public ai1(ci1 ci1Var, Context context) {
        super(context, null);
        this.a0 = ci1Var;
    }

    public final void R(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        ci1 ci1Var = this.a0;
        if (ci1Var.w.e1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, ci1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, ci1Var.w.getY());
        ci1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = ci1Var.w.getChildCount();
            ev evVar = ci1Var.w;
            if (i < childCount) {
                View childAt = evVar.getChildAt(i);
                RectF rectF2 = ci1Var.T0;
                if (rectF != null && ci1Var.w != null && childAt != null) {
                    rectF2.set(childAt.getX(), ci1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), ci1Var.w.getY() + childAt.getY() + childAt.getHeight());
                    z = !rectF2.intersect(rectF);
                } else {
                    z = false;
                }
                if (!z) {
                    if (childAt instanceof bf2) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        bf2 bf2Var = (bf2) childAt;
                        if (bf2Var.K0()) {
                            canvas.save();
                            canvas.translate(0.0f, bf2Var.c0);
                            bf2Var.L0(canvas, true, false);
                            canvas.restore();
                        }
                        canvas.restore();
                        ci1Var.w.drawChild(canvas, childAt, uptimeMillis);
                        if (bf2Var.n2()) {
                            canvas.save();
                            canvas.translate(bf2Var.getX(), bf2Var.getY());
                            bf2Var.h1(canvas);
                            canvas.restore();
                        }
                    } else {
                        boolean z2 = childAt instanceof hn1;
                        ev evVar2 = ci1Var.w;
                        if (z2) {
                            evVar2.drawChild(canvas, childAt, uptimeMillis);
                            canvas.save();
                            canvas.translate(childAt.getX(), childAt.getY());
                            ((hn1) childAt).J(canvas);
                            canvas.restore();
                        } else {
                            evVar2.drawChild(canvas, childAt, uptimeMillis);
                        }
                    }
                }
                i++;
            } else {
                evVar.getClass();
                canvas.restore();
                return;
            }
        }
    }
}
