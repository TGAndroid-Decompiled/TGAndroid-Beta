package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
public final class k52 implements m7, tl5, vl5, fe, oh0 {
    public final t52 a;

    public k52(t52 t52Var) {
        this.a = t52Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, s25 s25Var) {
        MotionEvent motionEvent2;
        t52 t52Var = this.a;
        if (t52Var.H != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-t52Var.H) / 2.0f);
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
        t52 t52Var = this.a;
        t52Var.f0 = false;
        t52Var.i0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        xa9 U;
        int L;
        t52 t52Var = this.a;
        fv fvVar = t52Var.M;
        if (i == 1 && !t52Var.I && fvVar.getChildCount() > 0 && (childAt = fvVar.getChildAt(0)) != null) {
            View G = fvVar.G(childAt);
            if (G == null) {
                U = null;
            } else {
                U = fvVar.U(G);
            }
            if (U != null && U.b() == 0) {
                if (t52Var.p0 == 0) {
                    L = 0;
                } else {
                    L = hm.L(66.0f);
                }
                int top = childAt.getTop();
                if (top < (-L)) {
                    g06 d = t52Var.E.d();
                    t52Var.G = ((i7f) a.j()).newCameraUpdateLatLngZoom((ul5) d.b, d.c);
                    fvVar.y0(0, top + L, null);
                }
            }
        }
    }

    @Override
    public final void j(int i) {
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
    public final void v(ie ieVar, int i) {
        this.a.b0();
    }
}
