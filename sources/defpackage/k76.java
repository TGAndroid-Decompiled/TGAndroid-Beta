package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
public final class k76 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final m76 b;

    public k76(m76 m76Var) {
        this.b = m76Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        vp9 W;
        if (this.a) {
            m76 m76Var = this.b;
            View m = m76Var.m(motionEvent);
            j76 j76Var = m76Var.y;
            if (m != null && (W = m76Var.L.W(m)) != null) {
                RecyclerView recyclerView = m76Var.L;
                int f = j76Var.f(recyclerView, W);
                WeakHashMap weakHashMap = m4d.a;
                if ((j76Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i = m76Var.x;
                    if (pointerId == i) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        m76Var.d = x;
                        m76Var.e = y;
                        m76Var.r = 0.0f;
                        m76Var.n = 0.0f;
                        if (j76Var.l()) {
                            m76Var.q(W, 2);
                        }
                    }
                }
            }
        }
    }
}
