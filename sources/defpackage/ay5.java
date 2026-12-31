package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
public final class ay5 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final cy5 b;

    public ay5(cy5 cy5Var) {
        this.b = cy5Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        rc9 W;
        if (this.a) {
            cy5 cy5Var = this.b;
            View m = cy5Var.m(motionEvent);
            zx5 zx5Var = cy5Var.y;
            if (m != null && (W = cy5Var.L.W(m)) != null) {
                RecyclerView recyclerView = cy5Var.L;
                int f = zx5Var.f(recyclerView, W);
                WeakHashMap weakHashMap = fqf.a;
                if ((zx5Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i = cy5Var.x;
                    if (pointerId == i) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        cy5Var.d = x;
                        cy5Var.e = y;
                        cy5Var.r = 0.0f;
                        cy5Var.n = 0.0f;
                        if (zx5Var.l()) {
                            cy5Var.q(W, 2);
                        }
                    }
                }
            }
        }
    }
}
