package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
public final class k16 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final m16 b;

    public k16(m16 m16Var) {
        this.b = m16Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        cj9 W;
        if (this.a) {
            m16 m16Var = this.b;
            View m = m16Var.m(motionEvent);
            j16 j16Var = m16Var.y;
            if (m != null && (W = m16Var.I.W(m)) != null) {
                RecyclerView recyclerView = m16Var.I;
                int f = j16Var.f(recyclerView, W);
                WeakHashMap weakHashMap = cvc.a;
                if ((j16Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i = m16Var.x;
                    if (pointerId == i) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        m16Var.d = x;
                        m16Var.e = y;
                        m16Var.r = 0.0f;
                        m16Var.n = 0.0f;
                        if (j16Var.l()) {
                            m16Var.q(W, 2);
                        }
                    }
                }
            }
        }
    }
}
