package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
public final class nw5 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final pw5 b;

    public nw5(pw5 pw5Var) {
        this.b = pw5Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        ub9 U;
        if (this.a) {
            pw5 pw5Var = this.b;
            View m = pw5Var.m(motionEvent);
            mw5 mw5Var = pw5Var.y;
            if (m != null && (U = pw5Var.I.U(m)) != null) {
                RecyclerView recyclerView = pw5Var.I;
                int f = mw5Var.f(recyclerView, U);
                WeakHashMap weakHashMap = hlc.a;
                if ((mw5Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i = pw5Var.x;
                    if (pointerId == i) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        pw5Var.d = x;
                        pw5Var.e = y;
                        pw5Var.r = 0.0f;
                        pw5Var.n = 0.0f;
                        if (mw5Var.l()) {
                            pw5Var.q(U, 2);
                        }
                    }
                }
            }
        }
    }
}
