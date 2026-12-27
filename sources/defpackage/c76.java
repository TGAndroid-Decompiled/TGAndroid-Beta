package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
public final class c76 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final e76 b;

    public c76(e76 e76Var) {
        this.b = e76Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        pp9 W;
        if (this.a) {
            e76 e76Var = this.b;
            View m = e76Var.m(motionEvent);
            b76 b76Var = e76Var.y;
            if (m != null && (W = e76Var.L.W(m)) != null) {
                RecyclerView recyclerView = e76Var.L;
                int f = b76Var.f(recyclerView, W);
                WeakHashMap weakHashMap = sne.a;
                if ((b76Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i = e76Var.x;
                    if (pointerId == i) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        e76Var.d = x;
                        e76Var.e = y;
                        e76Var.r = 0.0f;
                        e76Var.n = 0.0f;
                        if (b76Var.l()) {
                            e76Var.q(W, 2);
                        }
                    }
                }
            }
        }
    }
}
