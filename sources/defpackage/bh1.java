package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public abstract class bh1 extends kua {
    public final dh1 T;

    public bh1(dh1 dh1Var, Context context) {
        super(context, null);
        this.T = dh1Var;
    }

    public final void R(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        dh1 dh1Var = this.T;
        if (dh1Var.w.e1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, dh1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, dh1Var.w.getY());
        dh1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = dh1Var.w.getChildCount();
            xu xuVar = dh1Var.w;
            if (i < childCount) {
                View childAt = xuVar.getChildAt(i);
                RectF rectF2 = dh1Var.Q0;
                if (rectF != null && dh1Var.w != null && childAt != null) {
                    rectF2.set(childAt.getX(), dh1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), dh1Var.w.getY() + childAt.getY() + childAt.getHeight());
                    z = !rectF2.intersect(rectF);
                } else {
                    z = false;
                }
                if (!z) {
                    if (childAt instanceof qd2) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        qd2 qd2Var = (qd2) childAt;
                        if (qd2Var.K0()) {
                            canvas.save();
                            canvas.translate(0.0f, qd2Var.V);
                            qd2Var.L0(canvas, true, false);
                            canvas.restore();
                        }
                        canvas.restore();
                        dh1Var.w.drawChild(canvas, childAt, uptimeMillis);
                        if (qd2Var.k2()) {
                            canvas.save();
                            canvas.translate(qd2Var.getX(), qd2Var.getY());
                            qd2Var.h1(canvas);
                            canvas.restore();
                        }
                    } else {
                        boolean z2 = childAt instanceof km1;
                        xu xuVar2 = dh1Var.w;
                        if (z2) {
                            xuVar2.drawChild(canvas, childAt, uptimeMillis);
                            canvas.save();
                            canvas.translate(childAt.getX(), childAt.getY());
                            ((km1) childAt).K(canvas);
                            canvas.restore();
                        } else {
                            xuVar2.drawChild(canvas, childAt, uptimeMillis);
                        }
                    }
                }
                i++;
            } else {
                xuVar.getClass();
                canvas.restore();
                return;
            }
        }
    }
}
