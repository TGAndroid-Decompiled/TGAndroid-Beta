package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
public final class a06 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final c06 b;

    public a06(c06 c06Var) {
        this.b = c06Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        ig9 U;
        if (this.a) {
            c06 c06Var = this.b;
            View m = c06Var.m(motionEvent);
            zz5 zz5Var = c06Var.y;
            if (m != null && (U = c06Var.I.U(m)) != null) {
                RecyclerView recyclerView = c06Var.I;
                int f = zz5Var.f(recyclerView, U);
                WeakHashMap weakHashMap = aqc.a;
                if ((zz5Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i = c06Var.x;
                    if (pointerId == i) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        c06Var.d = x;
                        c06Var.e = y;
                        c06Var.r = 0.0f;
                        c06Var.n = 0.0f;
                        if (zz5Var.l()) {
                            c06Var.q(U, 2);
                        }
                    }
                }
            }
        }
    }
}
