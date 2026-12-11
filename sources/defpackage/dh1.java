package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public abstract class dh1 extends bva {
    public final fh1 T;

    public dh1(fh1 fh1Var, Context context) {
        super(context, null);
        this.T = fh1Var;
    }

    public final void R(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        fh1 fh1Var = this.T;
        if (fh1Var.w.e1()) {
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
            bv bvVar = fh1Var.w;
            if (i < childCount) {
                View childAt = bvVar.getChildAt(i);
                RectF rectF2 = fh1Var.Q0;
                if (rectF != null && fh1Var.w != null && childAt != null) {
                    rectF2.set(childAt.getX(), fh1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), fh1Var.w.getY() + childAt.getY() + childAt.getHeight());
                    z = !rectF2.intersect(rectF);
                } else {
                    z = false;
                }
                if (!z) {
                    if (childAt instanceof td2) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        td2 td2Var = (td2) childAt;
                        if (td2Var.M0()) {
                            canvas.save();
                            canvas.translate(0.0f, td2Var.V);
                            td2Var.N0(canvas, true, false);
                            canvas.restore();
                        }
                        canvas.restore();
                        fh1Var.w.drawChild(canvas, childAt, uptimeMillis);
                        if (td2Var.n2()) {
                            canvas.save();
                            canvas.translate(td2Var.getX(), td2Var.getY());
                            td2Var.j1(canvas);
                            canvas.restore();
                        }
                    } else {
                        boolean z2 = childAt instanceof mm1;
                        bv bvVar2 = fh1Var.w;
                        if (z2) {
                            bvVar2.drawChild(canvas, childAt, uptimeMillis);
                            canvas.save();
                            canvas.translate(childAt.getX(), childAt.getY());
                            ((mm1) childAt).G(canvas);
                            canvas.restore();
                        } else {
                            bvVar2.drawChild(canvas, childAt, uptimeMillis);
                        }
                    }
                }
                i++;
            } else {
                bvVar.getClass();
                canvas.restore();
                return;
            }
        }
    }
}
