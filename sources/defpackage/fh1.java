package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public abstract class fh1 extends hva {
    public final hh1 T;

    public fh1(hh1 hh1Var, Context context) {
        super(context, null);
        this.T = hh1Var;
    }

    public final void R(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        hh1 hh1Var = this.T;
        if (hh1Var.w.e1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, hh1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, hh1Var.w.getY());
        hh1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = hh1Var.w.getChildCount();
            cv cvVar = hh1Var.w;
            if (i < childCount) {
                View childAt = cvVar.getChildAt(i);
                RectF rectF2 = hh1Var.Q0;
                if (rectF != null && hh1Var.w != null && childAt != null) {
                    rectF2.set(childAt.getX(), hh1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), hh1Var.w.getY() + childAt.getY() + childAt.getHeight());
                    z = !rectF2.intersect(rectF);
                } else {
                    z = false;
                }
                if (!z) {
                    if (childAt instanceof vd2) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        vd2 vd2Var = (vd2) childAt;
                        if (vd2Var.K0()) {
                            canvas.save();
                            canvas.translate(0.0f, vd2Var.V);
                            vd2Var.L0(canvas, true, false);
                            canvas.restore();
                        }
                        canvas.restore();
                        hh1Var.w.drawChild(canvas, childAt, uptimeMillis);
                        if (vd2Var.k2()) {
                            canvas.save();
                            canvas.translate(vd2Var.getX(), vd2Var.getY());
                            vd2Var.h1(canvas);
                            canvas.restore();
                        }
                    } else {
                        boolean z2 = childAt instanceof pm1;
                        cv cvVar2 = hh1Var.w;
                        if (z2) {
                            cvVar2.drawChild(canvas, childAt, uptimeMillis);
                            canvas.save();
                            canvas.translate(childAt.getX(), childAt.getY());
                            ((pm1) childAt).H(canvas);
                            canvas.restore();
                        } else {
                            cvVar2.drawChild(canvas, childAt, uptimeMillis);
                        }
                    }
                }
                i++;
            } else {
                cvVar.getClass();
                canvas.restore();
                return;
            }
        }
    }
}
