package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
public final class gy5 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final iy5 b;

    public gy5(iy5 iy5Var) {
        this.b = iy5Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        pd9 U;
        if (this.a) {
            iy5 iy5Var = this.b;
            View m = iy5Var.m(motionEvent);
            fy5 fy5Var = iy5Var.y;
            if (m != null && (U = iy5Var.I.U(m)) != null) {
                RecyclerView recyclerView = iy5Var.I;
                int f = fy5Var.f(recyclerView, U);
                WeakHashMap weakHashMap = knc.a;
                if ((fy5Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i = iy5Var.x;
                    if (pointerId == i) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        iy5Var.d = x;
                        iy5Var.e = y;
                        iy5Var.r = 0.0f;
                        iy5Var.n = 0.0f;
                        if (fy5Var.l()) {
                            iy5Var.q(U, 2);
                        }
                    }
                }
            }
        }
    }
}
