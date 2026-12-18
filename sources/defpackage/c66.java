package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
public final class c66 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final e66 b;

    public c66(e66 e66Var) {
        this.b = e66Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        co9 W;
        if (this.a) {
            e66 e66Var = this.b;
            View m = e66Var.m(motionEvent);
            b66 b66Var = e66Var.y;
            if (m != null && (W = e66Var.L.W(m)) != null) {
                RecyclerView recyclerView = e66Var.L;
                int f = b66Var.f(recyclerView, W);
                WeakHashMap weakHashMap = c2d.a;
                if ((b66Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i = e66Var.x;
                    if (pointerId == i) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        e66Var.d = x;
                        e66Var.e = y;
                        e66Var.r = 0.0f;
                        e66Var.n = 0.0f;
                        if (b66Var.l()) {
                            e66Var.q(W, 2);
                        }
                    }
                }
            }
        }
    }
}
