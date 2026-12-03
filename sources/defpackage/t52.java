package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
public final class t52 implements m7, vn5, xn5, nd, mh0 {
    public final d62 a;

    public t52(d62 d62Var) {
        this.a = d62Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, l45 l45Var) {
        MotionEvent motionEvent2;
        d62 d62Var = this.a;
        if (d62Var.b0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-d62Var.b0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = l45Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override
    public final void b() {
        d62 d62Var = this.a;
        d62Var.w0 = false;
        d62Var.x0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        pd9 U;
        int M;
        d62 d62Var = this.a;
        su suVar = d62Var.g0;
        d62Var.r0();
        if (i == 1 && !d62Var.c0 && suVar.getChildCount() > 0 && (childAt = suVar.getChildAt(0)) != null) {
            View G = suVar.G(childAt);
            if (G == null) {
                U = null;
            } else {
                U = suVar.U(G);
            }
            if (U != null && U.b() == 0) {
                if (d62Var.G0 == 0) {
                    M = 0;
                } else {
                    M = pl.M(66.0f);
                }
                int top = childAt.getTop();
                if (top < (-M)) {
                    h26 d = d62Var.V.d();
                    d62Var.a0 = ((qaf) a.j()).newCameraUpdateLatLngZoom((wn5) d.b, d.c);
                    suVar.A0(0, top + M, null);
                }
            }
        }
    }

    @Override
    public final void k(int i) {
        i45 i45Var = this.a.V;
        if (i45Var != null) {
            if (i == 2) {
                i45Var.j(0);
            } else if (i == 3) {
                i45Var.j(1);
            } else if (i == 4) {
                i45Var.j(2);
            }
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        this.a.p0();
    }
}
