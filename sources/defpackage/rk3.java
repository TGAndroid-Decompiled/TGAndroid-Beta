package defpackage;

import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
public final class rk3 implements h1a, us4 {
    public final jl3 a;

    public rk3(jl3 jl3Var) {
        this.a = jl3Var;
    }

    @Override
    public final void C(hh3 hh3Var) {
        this.a.l5(hh3Var);
    }

    public final void a(yj4 yj4Var) {
        jl3 jl3Var = this.a;
        if (!jl3Var.v3) {
            return;
        }
        sk3 sk3Var = jl3Var.G0;
        if (sk3Var != null) {
            sk3Var.G0.remove(yj4Var);
            sk3 sk3Var2 = jl3Var.G0;
            String obj = jl3Var.n0.getSearchField().getText().toString();
            View currentView = sk3Var2.getCurrentView();
            boolean z = true;
            boolean z2 = !sk3Var2.k0;
            if (!TextUtils.isEmpty(sk3Var2.Q0)) {
                z = z2;
            }
            sk3Var2.Q0 = obj;
            sk3Var2.O(currentView, sk3Var2.getCurrentPosition(), obj, z);
        }
        jl3Var.D5(true, null, null, false, true);
        jl3Var.c0.a.l(jl3Var.b0.r);
    }

    @Override
    public final void finish() {
        Point point = pm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override
    public final void v(float f) {
        Point point = pm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
