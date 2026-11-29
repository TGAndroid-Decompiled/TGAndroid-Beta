package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
public final class fw5 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final hw5 b;

    public fw5(hw5 hw5Var) {
        this.b = hw5Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        xa9 U;
        if (this.a) {
            hw5 hw5Var = this.b;
            View m = hw5Var.m(motionEvent);
            ew5 ew5Var = hw5Var.y;
            if (m != null && (U = hw5Var.I.U(m)) != null) {
                RecyclerView recyclerView = hw5Var.I;
                int f = ew5Var.f(recyclerView, U);
                WeakHashMap weakHashMap = lkc.a;
                if ((ew5Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i = hw5Var.x;
                    if (pointerId == i) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        hw5Var.d = x;
                        hw5Var.e = y;
                        hw5Var.r = 0.0f;
                        hw5Var.n = 0.0f;
                        if (ew5Var.l()) {
                            hw5Var.q(U, 2);
                        }
                    }
                }
            }
        }
    }
}
