package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
public final class u06 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final w06 b;

    public u06(w06 w06Var) {
        this.b = w06Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        bh9 V;
        if (this.a) {
            w06 w06Var = this.b;
            View m = w06Var.m(motionEvent);
            t06 t06Var = w06Var.y;
            if (m != null && (V = w06Var.I.V(m)) != null) {
                RecyclerView recyclerView = w06Var.I;
                int f = t06Var.f(recyclerView, V);
                WeakHashMap weakHashMap = jrc.a;
                if ((t06Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i = w06Var.x;
                    if (pointerId == i) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        w06Var.d = x;
                        w06Var.e = y;
                        w06Var.r = 0.0f;
                        w06Var.n = 0.0f;
                        if (t06Var.l()) {
                            w06Var.q(V, 2);
                        }
                    }
                }
            }
        }
    }
}
