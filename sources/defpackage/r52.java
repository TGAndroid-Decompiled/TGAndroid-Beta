package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
public final class r52 implements o7, wq5, yq5, vd, xh0 {
    public final c62 a;

    public r52(c62 c62Var) {
        this.a = c62Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, g75 g75Var) {
        MotionEvent motionEvent2;
        c62 c62Var = this.a;
        if (c62Var.b0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-c62Var.b0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = g75Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override
    public final void b() {
        c62 c62Var = this.a;
        c62Var.w0 = false;
        c62Var.y0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        cj9 W;
        int M;
        c62 c62Var = this.a;
        cv cvVar = c62Var.g0;
        c62Var.s0();
        if (i == 1 && !c62Var.c0 && cvVar.getChildCount() > 0 && (childAt = cvVar.getChildAt(0)) != null) {
            View I = cvVar.I(childAt);
            if (I == null) {
                W = null;
            } else {
                W = cvVar.W(I);
            }
            if (W != null && W.b() == 0) {
                if (c62Var.G0 == 0) {
                    M = 0;
                } else {
                    M = bm.M(66.0f);
                }
                int top = childAt.getTop();
                if (top < (-M)) {
                    r15 d = c62Var.V.d();
                    c62Var.a0 = ((lif) a.j()).newCameraUpdateLatLngZoom((xq5) d.b, d.a);
                    cvVar.C0(0, top + M, null);
                }
            }
        }
    }

    @Override
    public final void k(int i) {
        d75 d75Var = this.a.V;
        if (d75Var != null) {
            if (i == 2) {
                d75Var.j(0);
            } else if (i == 3) {
                d75Var.j(1);
            } else if (i == 4) {
                d75Var.j(2);
            }
        }
    }

    @Override
    public final void u(de deVar, int i) {
        this.a.q0();
    }
}
