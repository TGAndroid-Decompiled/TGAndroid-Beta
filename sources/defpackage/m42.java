package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
public final class m42 implements o7, in5, kn5, te, hi0 {
    public final x42 a;

    public m42(x42 x42Var) {
        this.a = x42Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, s55 s55Var) {
        MotionEvent motionEvent2;
        x42 x42Var = this.a;
        if (x42Var.e0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-x42Var.e0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = s55Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override
    public final void b() {
        x42 x42Var = this.a;
        x42Var.z0 = false;
        x42Var.x0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        rc9 W;
        int M;
        x42 x42Var = this.a;
        pv pvVar = x42Var.j0;
        x42Var.r0();
        if (i == 1 && !x42Var.f0 && pvVar.getChildCount() > 0 && (childAt = pvVar.getChildAt(0)) != null) {
            View I = pvVar.I(childAt);
            if (I == null) {
                W = null;
            } else {
                W = pvVar.W(I);
            }
            if (W != null && W.b() == 0) {
                if (x42Var.J0 == 0) {
                    M = 0;
                } else {
                    M = pm.M(66.0f);
                }
                int top = childAt.getTop();
                if (top < (-M)) {
                    wz4 d = x42Var.b0.d();
                    x42Var.d0 = ((wii) a.j()).newCameraUpdateLatLngZoom((jn5) d.b, d.a);
                    pvVar.C0(0, top + M, null);
                }
            }
        }
    }

    @Override
    public final void l(int i) {
        p55 p55Var = this.a.b0;
        if (p55Var != null) {
            if (i == 2) {
                p55Var.j(0);
            } else if (i == 3) {
                p55Var.j(1);
            } else if (i == 4) {
                p55Var.j(2);
            }
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        this.a.p0();
    }
}
