package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
public final class hy5 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final jy5 b;

    public hy5(jy5 jy5Var) {
        this.b = jy5Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        pd9 U;
        if (this.a) {
            jy5 jy5Var = this.b;
            View m = jy5Var.m(motionEvent);
            gy5 gy5Var = jy5Var.y;
            if (m != null && (U = jy5Var.I.U(m)) != null) {
                RecyclerView recyclerView = jy5Var.I;
                int f = gy5Var.f(recyclerView, U);
                WeakHashMap weakHashMap = knc.a;
                if ((gy5Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i = jy5Var.x;
                    if (pointerId == i) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        jy5Var.d = x;
                        jy5Var.e = y;
                        jy5Var.r = 0.0f;
                        jy5Var.n = 0.0f;
                        if (gy5Var.l()) {
                            jy5Var.q(U, 2);
                        }
                    }
                }
            }
        }
    }
}
