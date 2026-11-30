package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
public final class o42 implements m7, yk5, al5, ed, ng0 {
    public final x42 a;

    public o42(x42 x42Var) {
        this.a = x42Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, x15 x15Var) {
        MotionEvent motionEvent2;
        x42 x42Var = this.a;
        if (x42Var.H != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-x42Var.H) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = x15Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override
    public final void b() {
        x42 x42Var = this.a;
        x42Var.f0 = false;
        x42Var.h0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        na9 U;
        int M;
        x42 x42Var = this.a;
        fu fuVar = x42Var.M;
        if (i == 1 && !x42Var.I && fuVar.getChildCount() > 0 && (childAt = fuVar.getChildAt(0)) != null) {
            View G = fuVar.G(childAt);
            if (G == null) {
                U = null;
            } else {
                U = fuVar.U(G);
            }
            if (U != null && U.b() == 0) {
                if (x42Var.p0 == 0) {
                    M = 0;
                } else {
                    M = gl.M(66.0f);
                }
                int top = childAt.getTop();
                if (top < (-M)) {
                    lz5 d = x42Var.E.d();
                    x42Var.G = ((w6f) a.j()).newCameraUpdateLatLngZoom((zk5) d.b, d.c);
                    fuVar.z0(0, top + M, null);
                }
            }
        }
    }

    @Override
    public final void g(int i) {
        u15 u15Var = this.a.E;
        if (u15Var != null) {
            if (i == 2) {
                u15Var.j(0);
            } else if (i == 3) {
                u15Var.j(1);
            } else if (i == 4) {
                u15Var.j(2);
            }
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        this.a.a0();
    }
}
