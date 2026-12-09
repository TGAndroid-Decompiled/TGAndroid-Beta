package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
public final class b62 implements o7, mp5, op5, vd, wh0 {
    public final l62 a;

    public b62(l62 l62Var) {
        this.a = l62Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, d65 d65Var) {
        MotionEvent motionEvent2;
        l62 l62Var = this.a;
        if (l62Var.b0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-l62Var.b0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = d65Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override
    public final void b() {
        l62 l62Var = this.a;
        l62Var.w0 = false;
        l62Var.x0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        ig9 U;
        int M;
        l62 l62Var = this.a;
        cv cvVar = l62Var.g0;
        l62Var.r0();
        if (i == 1 && !l62Var.c0 && cvVar.getChildCount() > 0 && (childAt = cvVar.getChildAt(0)) != null) {
            View G = cvVar.G(childAt);
            if (G == null) {
                U = null;
            } else {
                U = cvVar.U(G);
            }
            if (U != null && U.b() == 0) {
                if (l62Var.G0 == 0) {
                    M = 0;
                } else {
                    M = bm.M(66.0f);
                }
                int top = childAt.getTop();
                if (top < (-M)) {
                    p05 d = l62Var.V.d();
                    l62Var.a0 = ((edf) a.j()).newCameraUpdateLatLngZoom((np5) d.b, d.a);
                    cvVar.A0(0, top + M, null);
                }
            }
        }
    }

    @Override
    public final void k(int i) {
        a65 a65Var = this.a.V;
        if (a65Var != null) {
            if (i == 2) {
                a65Var.j(0);
            } else if (i == 3) {
                a65Var.j(1);
            } else if (i == 4) {
                a65Var.j(2);
            }
        }
    }

    @Override
    public final void m(de deVar, int i) {
        this.a.p0();
    }
}
