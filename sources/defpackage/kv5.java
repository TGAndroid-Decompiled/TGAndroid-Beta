package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
public final class kv5 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final mv5 b;

    public kv5(mv5 mv5Var) {
        this.b = mv5Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        na9 U;
        if (this.a) {
            mv5 mv5Var = this.b;
            View m = mv5Var.m(motionEvent);
            jv5 jv5Var = mv5Var.y;
            if (m != null && (U = mv5Var.I.U(m)) != null) {
                RecyclerView recyclerView = mv5Var.I;
                int f = jv5Var.f(recyclerView, U);
                WeakHashMap weakHashMap = zjc.a;
                if ((jv5Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i = mv5Var.x;
                    if (pointerId == i) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        mv5Var.d = x;
                        mv5Var.e = y;
                        mv5Var.r = 0.0f;
                        mv5Var.n = 0.0f;
                        if (jv5Var.l()) {
                            mv5Var.q(U, 2);
                        }
                    }
                }
            }
        }
    }
}
