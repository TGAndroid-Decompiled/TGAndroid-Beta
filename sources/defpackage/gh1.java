package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public abstract class gh1 extends pwa {
    public final ih1 U;

    public gh1(ih1 ih1Var, Context context) {
        super(context, null);
        this.U = ih1Var;
    }

    public final void R(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        ih1 ih1Var = this.U;
        if (ih1Var.w.e1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, ih1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, ih1Var.w.getY());
        ih1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = ih1Var.w.getChildCount();
            cv cvVar = ih1Var.w;
            if (i < childCount) {
                View childAt = cvVar.getChildAt(i);
                RectF rectF2 = ih1Var.Q0;
                if (rectF != null && ih1Var.w != null && childAt != null) {
                    rectF2.set(childAt.getX(), ih1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), ih1Var.w.getY() + childAt.getY() + childAt.getHeight());
                    z = !rectF2.intersect(rectF);
                } else {
                    z = false;
                }
                if (!z) {
                    if (childAt instanceof yd2) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        yd2 yd2Var = (yd2) childAt;
                        if (yd2Var.K0()) {
                            canvas.save();
                            canvas.translate(0.0f, yd2Var.W);
                            yd2Var.L0(canvas, true, false);
                            canvas.restore();
                        }
                        canvas.restore();
                        ih1Var.w.drawChild(canvas, childAt, uptimeMillis);
                        if (yd2Var.m2()) {
                            canvas.save();
                            canvas.translate(yd2Var.getX(), yd2Var.getY());
                            yd2Var.h1(canvas);
                            canvas.restore();
                        }
                    } else {
                        boolean z2 = childAt instanceof lm1;
                        cv cvVar2 = ih1Var.w;
                        if (z2) {
                            cvVar2.drawChild(canvas, childAt, uptimeMillis);
                            canvas.save();
                            canvas.translate(childAt.getX(), childAt.getY());
                            ((lm1) childAt).L(canvas);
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
