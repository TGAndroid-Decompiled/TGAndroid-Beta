package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
public final class p52 implements m7, mq5, oq5, re, ni0 {
    public final a62 a;

    public p52(a62 a62Var) {
        this.a = a62Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, m85 m85Var) {
        MotionEvent motionEvent2;
        a62 a62Var = this.a;
        if (a62Var.e0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-a62Var.e0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = m85Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override
    public final void b() {
        a62 a62Var = this.a;
        a62Var.z0 = false;
        a62Var.y0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        kg9 W;
        int M;
        a62 a62Var = this.a;
        ov ovVar = a62Var.j0;
        a62Var.s0();
        if (i == 1 && !a62Var.f0 && ovVar.getChildCount() > 0 && (childAt = ovVar.getChildAt(0)) != null) {
            View I = ovVar.I(childAt);
            if (I == null) {
                W = null;
            } else {
                W = ovVar.W(I);
            }
            if (W != null && W.b() == 0) {
                if (a62Var.J0 == 0) {
                    M = 0;
                } else {
                    M = nm.M(66.0f);
                }
                int top = childAt.getTop();
                if (top < (-M)) {
                    l25 d = a62Var.b0.d();
                    a62Var.d0 = ((q7i) a.j()).newCameraUpdateLatLngZoom((nq5) d.b, d.a);
                    ovVar.C0(0, top + M, null);
                }
            }
        }
    }

    @Override
    public final void h(int i) {
        j85 j85Var = this.a.b0;
        if (j85Var != null) {
            if (i == 2) {
                j85Var.j(0);
            } else if (i == 3) {
                j85Var.j(1);
            } else if (i == 4) {
                j85Var.j(2);
            }
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        this.a.q0();
    }
}
