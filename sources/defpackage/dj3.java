package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
public final class dj3 extends bi9 {
    public final byte f3;
    public final cl3 g3;

    public dj3(cl3 cl3Var, Context context, byte b) {
        super(context, null);
        this.f3 = b;
        this.g3 = cl3Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        switch (this.f3) {
            case 1:
                cl3 cl3Var = this.g3;
                ArrayList arrayList = cl3Var.Q;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    jj3 jj3Var = (jj3) getChildAt(i2);
                    int U = RecyclerView.U(jj3Var);
                    jj3Var.b = U;
                    boolean z2 = true;
                    jj3Var.a = true;
                    if (U == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jj3Var.d = z;
                    if (U != cl3Var.E.size() - 1) {
                        z2 = false;
                    }
                    jj3Var.c = z2;
                    arrayList.add(jj3Var);
                }
                Collections.sort(arrayList, cl3Var.x0);
                while (i < arrayList.size()) {
                    jj3 jj3Var2 = (jj3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(jj3Var2.getX(), jj3Var2.getY());
                    if (jj3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-bm.M(4.0f), -bm.M(4.0f), bm.M(50.0f), bm.M(50.0f), (int) (jj3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(jj3Var2.getScaleX(), jj3Var2.getScaleY(), bm.M(14.0f), jj3Var2.getCy());
                    jj3Var2.draw(canvas2);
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
        switch (this.f3) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    cl3 cl3Var = this.g3;
                    if (cl3Var.d0 > 0.2f || cl3Var.getAlpha() == 0.0f) {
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
        switch (this.f3) {
            case 0:
                if (this.g3.Q.contains(view)) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 1:
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.f3) {
            case 0:
                ArrayList arrayList = this.g3.c0;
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
        switch (this.f3) {
            case 1:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void q0(int i) {
        switch (this.f3) {
            case 1:
                in5 in5Var = this.g3.K;
                if (in5Var != null) {
                    in5Var.f(true);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
