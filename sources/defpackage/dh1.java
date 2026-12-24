package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public abstract class dh1 extends oya {
    public final fh1 U;

    public dh1(fh1 fh1Var, Context context) {
        super(context, null);
        this.U = fh1Var;
    }

    public final void R(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        fh1 fh1Var = this.U;
        if (fh1Var.w.f1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, fh1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, fh1Var.w.getY());
        fh1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = fh1Var.w.getChildCount();
            cv cvVar = fh1Var.w;
            if (i < childCount) {
                View childAt = cvVar.getChildAt(i);
                RectF rectF2 = fh1Var.Q0;
                if (rectF != null && fh1Var.w != null && childAt != null) {
                    rectF2.set(childAt.getX(), fh1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), fh1Var.w.getY() + childAt.getY() + childAt.getHeight());
                    z = !rectF2.intersect(rectF);
                } else {
                    z = false;
                }
                if (!z) {
                    if (childAt instanceof yd2) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        yd2 yd2Var = (yd2) childAt;
                        if (yd2Var.L0()) {
                            canvas.save();
                            canvas.translate(0.0f, yd2Var.W);
                            yd2Var.M0(canvas, true, false);
                            canvas.restore();
                        }
                        canvas.restore();
                        fh1Var.w.drawChild(canvas, childAt, uptimeMillis);
                        if (yd2Var.s2()) {
                            canvas.save();
                            canvas.translate(yd2Var.getX(), yd2Var.getY());
                            yd2Var.i1(canvas);
                            canvas.restore();
                        }
                    } else {
                        boolean z2 = childAt instanceof im1;
                        cv cvVar2 = fh1Var.w;
                        if (z2) {
                            cvVar2.drawChild(canvas, childAt, uptimeMillis);
                            canvas.save();
                            canvas.translate(childAt.getX(), childAt.getY());
                            ((im1) childAt).K(canvas);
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
