package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
public final class fy5 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final hy5 b;

    public fy5(hy5 hy5Var) {
        this.b = hy5Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        od9 U;
        if (this.a) {
            hy5 hy5Var = this.b;
            View m = hy5Var.m(motionEvent);
            ey5 ey5Var = hy5Var.y;
            if (m != null && (U = hy5Var.I.U(m)) != null) {
                RecyclerView recyclerView = hy5Var.I;
                int f = ey5Var.f(recyclerView, U);
                WeakHashMap weakHashMap = jnc.a;
                if ((ey5Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i = hy5Var.x;
                    if (pointerId == i) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        hy5Var.d = x;
                        hy5Var.e = y;
                        hy5Var.r = 0.0f;
                        hy5Var.n = 0.0f;
                        if (ey5Var.l()) {
                            hy5Var.q(U, 2);
                        }
                    }
                }
            }
        }
    }
}
