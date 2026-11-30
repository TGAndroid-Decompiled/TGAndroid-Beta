package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
public final class o42 implements m7, cm5, em5, fd, ng0 {
    public final x42 a;

    public o42(x42 x42Var) {
        this.a = x42Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, s25 s25Var) {
        MotionEvent motionEvent2;
        x42 x42Var = this.a;
        if (x42Var.H != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-x42Var.H) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = s25Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override
    public final void b() {
        x42 x42Var = this.a;
        x42Var.f0 = false;
        x42Var.i0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        ub9 U;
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
                    M = hl.M(66.0f);
                }
                int top = childAt.getTop();
                if (top < (-M)) {
                    o06 d = x42Var.E.d();
                    x42Var.G = ((o8f) a.j()).newCameraUpdateLatLngZoom((dm5) d.b, d.c);
                    fuVar.z0(0, top + M, null);
                }
            }
        }
    }

    @Override
    public final void m(int i) {
        p25 p25Var = this.a.E;
        if (p25Var != null) {
            if (i == 2) {
                p25Var.j(0);
            } else if (i == 3) {
                p25Var.j(1);
            } else if (i == 4) {
                p25Var.j(2);
            }
        }
    }

    @Override
    public final void u(id idVar, int i) {
        this.a.b0();
    }
}
