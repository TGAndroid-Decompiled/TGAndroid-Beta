package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
public final class sj3 extends kf9 {
    public final byte i3;
    public final ql3 j3;

    public sj3(ql3 ql3Var, Context context, byte b) {
        super(context, null);
        this.i3 = b;
        this.j3 = ql3Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        switch (this.i3) {
            case 1:
                ql3 ql3Var = this.j3;
                ArrayList arrayList = ql3Var.T;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    yj3 yj3Var = (yj3) getChildAt(i2);
                    int U = RecyclerView.U(yj3Var);
                    yj3Var.b = U;
                    boolean z2 = true;
                    yj3Var.a = true;
                    if (U == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yj3Var.d = z;
                    if (U != ql3Var.H.size() - 1) {
                        z2 = false;
                    }
                    yj3Var.c = z2;
                    arrayList.add(yj3Var);
                }
                Collections.sort(arrayList, ql3Var.A0);
                while (i < arrayList.size()) {
                    yj3 yj3Var2 = (yj3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(yj3Var2.getX(), yj3Var2.getY());
                    if (yj3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-nm.M(4.0f), -nm.M(4.0f), nm.M(50.0f), nm.M(50.0f), (int) (yj3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(yj3Var2.getScaleX(), yj3Var2.getScaleY(), nm.M(14.0f), yj3Var2.getCy());
                    yj3Var2.draw(canvas2);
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
        switch (this.i3) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    ql3 ql3Var = this.j3;
                    if (ql3Var.g0 > 0.2f || ql3Var.getAlpha() == 0.0f) {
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
        switch (this.i3) {
            case 0:
                if (this.j3.T.contains(view)) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.i3) {
            case 0:
                ArrayList arrayList = this.j3.f0;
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
        switch (this.i3) {
            case 1:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void q0(int i) {
        switch (this.i3) {
            case 1:
                ym5 ym5Var = this.j3.N;
                if (ym5Var != null) {
                    ym5Var.f(true);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
