package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
public final class q52 implements m7, oq5, qq5, re, ni0 {
    public final b62 a;

    public q52(b62 b62Var) {
        this.a = b62Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, n85 n85Var) {
        MotionEvent motionEvent2;
        b62 b62Var = this.a;
        if (b62Var.e0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-b62Var.e0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = n85Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override
    public final void b() {
        b62 b62Var = this.a;
        b62Var.z0 = false;
        b62Var.y0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        ci9 W;
        int M;
        b62 b62Var = this.a;
        ov ovVar = b62Var.j0;
        b62Var.s0();
        if (i == 1 && !b62Var.f0 && ovVar.getChildCount() > 0 && (childAt = ovVar.getChildAt(0)) != null) {
            View I = ovVar.I(childAt);
            if (I == null) {
                W = null;
            } else {
                W = ovVar.W(I);
            }
            if (W != null && W.b() == 0) {
                if (b62Var.J0 == 0) {
                    M = 0;
                } else {
                    M = nm.M(66.0f);
                }
                int top = childAt.getTop();
                if (top < (-M)) {
                    m25 d = b62Var.b0.d();
                    b62Var.d0 = ((jbi) a.j()).newCameraUpdateLatLngZoom((pq5) d.b, d.a);
                    ovVar.C0(0, top + M, null);
                }
            }
        }
    }

    @Override
    public final void h(int i) {
        k85 k85Var = this.a.b0;
        if (k85Var != null) {
            if (i == 2) {
                k85Var.j(0);
            } else if (i == 3) {
                k85Var.j(1);
            } else if (i == 4) {
                k85Var.j(2);
            }
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        this.a.q0();
    }
}
