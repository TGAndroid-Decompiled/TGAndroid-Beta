package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
public final class f52 implements m7, zm5, bn5, ed, yg0 {
    public final p52 a;

    public f52(p52 p52Var) {
        this.a = p52Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, p35 p35Var) {
        MotionEvent motionEvent2;
        p52 p52Var = this.a;
        if (p52Var.b0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-p52Var.b0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = p35Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override
    public final void b() {
        p52 p52Var = this.a;
        p52Var.w0 = false;
        p52Var.x0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        zc9 U;
        int M;
        p52 p52Var = this.a;
        eu euVar = p52Var.g0;
        p52Var.r0();
        if (i == 1 && !p52Var.c0 && euVar.getChildCount() > 0 && (childAt = euVar.getChildAt(0)) != null) {
            View G = euVar.G(childAt);
            if (G == null) {
                U = null;
            } else {
                U = euVar.U(G);
            }
            if (U != null && U.b() == 0) {
                if (p52Var.G0 == 0) {
                    M = 0;
                } else {
                    M = gl.M(66.0f);
                }
                int top = childAt.getTop();
                if (top < (-M)) {
                    l16 d = p52Var.V.d();
                    p52Var.a0 = ((r9f) a.j()).newCameraUpdateLatLngZoom((an5) d.b, d.c);
                    euVar.A0(0, top + M, null);
                }
            }
        }
    }

    @Override
    public final void k(int i) {
        m35 m35Var = this.a.V;
        if (m35Var != null) {
            if (i == 2) {
                m35Var.j(0);
            } else if (i == 3) {
                m35Var.j(1);
            } else if (i == 4) {
                m35Var.j(2);
            }
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        this.a.p0();
    }
}
