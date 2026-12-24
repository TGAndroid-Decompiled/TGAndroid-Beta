package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class pk1 extends to9 {
    public final Activity c;
    public final h8c d;
    public final int e;
    public final rk1 f;

    public pk1(rk1 rk1Var, Activity activity, h8c h8cVar, int i) {
        this.f = rk1Var;
        this.c = activity;
        this.d = h8cVar;
        this.e = i;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override
    public final int b() {
        gq7 gq7Var = pq7.v1(this.e).K3;
        if (gq7Var == null) {
            return 0;
        }
        return gq7Var.c.size();
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        qk1 qk1Var = (qk1) vp9Var.a;
        n9c.h(l8c.X5, this.d, qk1Var);
        if (i == this.f.e) {
            z = true;
        } else {
            z = false;
        }
        qk1Var.s = z;
        qk1Var.w.g(z, true);
        qk1Var.invalidate();
        gq7 gq7Var = pq7.v1(this.e).K3;
        if (gq7Var != null) {
            ArrayList arrayList = gq7Var.c;
            if (i >= 0 && i < arrayList.size()) {
                qk1Var.a((fq7) arrayList.get(i));
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        return new vp9(new qk1(this.f, this.c));
    }
}
