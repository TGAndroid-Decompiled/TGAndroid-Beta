package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
public final class s52 implements n7, co5, eo5, nd, mh0 {
    public final c62 a;

    public s52(c62 c62Var) {
        this.a = c62Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, t45 t45Var) {
        MotionEvent motionEvent2;
        c62 c62Var = this.a;
        if (c62Var.b0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-c62Var.b0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = t45Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override
    public final void b() {
        c62 c62Var = this.a;
        c62Var.w0 = false;
        c62Var.x0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        ue9 U;
        int M;
        c62 c62Var = this.a;
        su suVar = c62Var.g0;
        c62Var.r0();
        if (i == 1 && !c62Var.c0 && suVar.getChildCount() > 0 && (childAt = suVar.getChildAt(0)) != null) {
            View G = suVar.G(childAt);
            if (G == null) {
                U = null;
            } else {
                U = suVar.U(G);
            }
            if (U != null && U.b() == 0) {
                if (c62Var.G0 == 0) {
                    M = 0;
                } else {
                    M = pl.M(66.0f);
                }
                int top = childAt.getTop();
                if (top < (-M)) {
                    q26 d = c62Var.V.d();
                    c62Var.a0 = ((fcf) a.j()).newCameraUpdateLatLngZoom((do5) d.b, d.c);
                    suVar.A0(0, top + M, null);
                }
            }
        }
    }

    @Override
    public final void h(int i) {
        q45 q45Var = this.a.V;
        if (q45Var != null) {
            if (i == 2) {
                q45Var.j(0);
            } else if (i == 3) {
                q45Var.j(1);
            } else if (i == 4) {
                q45Var.j(2);
            }
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        this.a.p0();
    }
}
