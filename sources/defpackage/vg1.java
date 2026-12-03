package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public abstract class vg1 extends osa {
    public final xg1 q0;

    public vg1(xg1 xg1Var, Context context) {
        super(context, null);
        this.q0 = xg1Var;
    }

    public final void Z(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        xg1 xg1Var = this.q0;
        if (xg1Var.w.d1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, xg1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, xg1Var.w.getY());
        xg1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = xg1Var.w.getChildCount();
            ru ruVar = xg1Var.w;
            if (i < childCount) {
                View childAt = ruVar.getChildAt(i);
                RectF rectF2 = xg1Var.Q0;
                if (rectF != null && xg1Var.w != null && childAt != null) {
                    rectF2.set(childAt.getX(), xg1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), xg1Var.w.getY() + childAt.getY() + childAt.getHeight());
                    z = !rectF2.intersect(rectF);
                } else {
                    z = false;
                }
                if (!z) {
                    if (childAt instanceof ld2) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        ld2 ld2Var = (ld2) childAt;
                        if (ld2Var.L0()) {
                            canvas.save();
                            canvas.translate(0.0f, ld2Var.W);
                            ld2Var.M0(canvas, true, false);
                            canvas.restore();
                        }
                        canvas.restore();
                        xg1Var.w.drawChild(canvas, childAt, uptimeMillis);
                        if (ld2Var.l2()) {
                            canvas.save();
                            canvas.translate(ld2Var.getX(), ld2Var.getY());
                            ld2Var.i1(canvas);
                            canvas.restore();
                        }
                    } else {
                        boolean z2 = childAt instanceof em1;
                        ru ruVar2 = xg1Var.w;
                        if (z2) {
                            ruVar2.drawChild(canvas, childAt, uptimeMillis);
                            canvas.save();
                            canvas.translate(childAt.getX(), childAt.getY());
                            ((em1) childAt).L(canvas);
                            canvas.restore();
                        } else {
                            ruVar2.drawChild(canvas, childAt, uptimeMillis);
                        }
                    }
                }
                i++;
            } else {
                ruVar.getClass();
                canvas.restore();
                return;
            }
        }
    }
}
