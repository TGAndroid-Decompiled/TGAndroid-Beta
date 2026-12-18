package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
public final class tl3 extends bn9 {
    public final byte j3;
    public final qn3 k3;

    public tl3(qn3 qn3Var, Context context, byte b) {
        super(context, null);
        this.j3 = b;
        this.k3 = qn3Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        switch (this.j3) {
            case 1:
                qn3 qn3Var = this.k3;
                ArrayList arrayList = qn3Var.T;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    yl3 yl3Var = (yl3) getChildAt(i2);
                    int U = RecyclerView.U(yl3Var);
                    yl3Var.b = U;
                    boolean z2 = true;
                    yl3Var.a = true;
                    if (U == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yl3Var.d = z;
                    if (U != qn3Var.H.size() - 1) {
                        z2 = false;
                    }
                    yl3Var.c = z2;
                    arrayList.add(yl3Var);
                }
                Collections.sort(arrayList, qn3Var.A0);
                while (i < arrayList.size()) {
                    yl3 yl3Var2 = (yl3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(yl3Var2.getX(), yl3Var2.getY());
                    if (yl3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-cm.M(4.0f), -cm.M(4.0f), cm.M(50.0f), cm.M(50.0f), (int) (yl3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(yl3Var2.getScaleX(), yl3Var2.getScaleY(), cm.M(14.0f), yl3Var2.getCy());
                    yl3Var2.draw(canvas2);
                    canvas2.restoreToCount(save);
                    i++;
                    canvas = canvas2;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.j3) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    qn3 qn3Var = this.k3;
                    if (qn3Var.g0 > 0.2f || qn3Var.getAlpha() == 0.0f) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return false;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.j3) {
            case 0:
                if (this.k3.T.contains(view)) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.j3) {
            case 1:
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.j3) {
            case 0:
                ArrayList arrayList = this.k3.f0;
                super.onLayout(z, i, i2, i3, i4);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((Runnable) arrayList.get(i5)).run();
                }
                arrayList.clear();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.j3) {
            case 1:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void q0(int i) {
        switch (this.j3) {
            case 1:
                pr5 pr5Var = this.k3.N;
                if (pr5Var != null) {
                    pr5Var.f(true);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
