package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public abstract class ug1 extends rpa {
    public final wg1 m0;

    public ug1(wg1 wg1Var, Context context) {
        super(context, null);
        this.m0 = wg1Var;
    }

    public final void X(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        wg1 wg1Var = this.m0;
        if (wg1Var.w.b1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, wg1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, wg1Var.w.getY());
        wg1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = wg1Var.w.getChildCount();
            fv fvVar = wg1Var.w;
            if (i < childCount) {
                View childAt = fvVar.getChildAt(i);
                RectF rectF2 = wg1Var.Q0;
                if (rectF != null && wg1Var.w != null && childAt != null) {
                    rectF2.set(childAt.getX(), wg1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), wg1Var.w.getY() + childAt.getY() + childAt.getHeight());
                    z = !rectF2.intersect(rectF);
                } else {
                    z = false;
                }
                if (!z) {
                    if (childAt instanceof bd2) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        bd2 bd2Var = (bd2) childAt;
                        if (bd2Var.L0()) {
                            canvas.save();
                            canvas.translate(0.0f, bd2Var.W);
                            bd2Var.M0(canvas, true, false);
                            canvas.restore();
                        }
                        canvas.restore();
                        wg1Var.w.drawChild(canvas, childAt, uptimeMillis);
                        if (bd2Var.l2()) {
                            canvas.save();
                            canvas.translate(bd2Var.getX(), bd2Var.getY());
                            bd2Var.i1(canvas);
                            canvas.restore();
                        }
                    } else {
                        boolean z2 = childAt instanceof dm1;
                        fv fvVar2 = wg1Var.w;
                        if (z2) {
                            fvVar2.drawChild(canvas, childAt, uptimeMillis);
                            canvas.save();
                            canvas.translate(childAt.getX(), childAt.getY());
                            ((dm1) childAt).K(canvas);
                            canvas.restore();
                        } else {
                            fvVar2.drawChild(canvas, childAt, uptimeMillis);
                        }
                    }
                }
                i++;
            } else {
                fvVar.getClass();
                canvas.restore();
                return;
            }
        }
    }
}
