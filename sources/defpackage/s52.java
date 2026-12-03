package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
public final class s52 implements m7, tn5, vn5, md, lh0 {
    public final c62 a;

    public s52(c62 c62Var) {
        this.a = c62Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, j45 j45Var) {
        MotionEvent motionEvent2;
        c62 c62Var = this.a;
        if (c62Var.b0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-c62Var.b0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = j45Var.a(motionEvent).booleanValue();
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
        od9 U;
        int M;
        c62 c62Var = this.a;
        ru ruVar = c62Var.g0;
        c62Var.r0();
        if (i == 1 && !c62Var.c0 && ruVar.getChildCount() > 0 && (childAt = ruVar.getChildAt(0)) != null) {
            View G = ruVar.G(childAt);
            if (G == null) {
                U = null;
            } else {
                U = ruVar.U(G);
            }
            if (U != null && U.b() == 0) {
                if (c62Var.G0 == 0) {
                    M = 0;
                } else {
                    M = ol.M(66.0f);
                }
                int top = childAt.getTop();
                if (top < (-M)) {
                    f26 d = c62Var.V.d();
                    c62Var.a0 = ((qaf) a.j()).newCameraUpdateLatLngZoom((un5) d.b, d.c);
                    ruVar.A0(0, top + M, null);
                }
            }
        }
    }

    @Override
    public final void k(int i) {
        g45 g45Var = this.a.V;
        if (g45Var != null) {
            if (i == 2) {
                g45Var.j(0);
            } else if (i == 3) {
                g45Var.j(1);
            } else if (i == 4) {
                g45Var.j(2);
            }
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        this.a.p0();
    }
}
