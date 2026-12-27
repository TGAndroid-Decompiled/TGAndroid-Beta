package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class jk1 extends no9 {
    public final Activity c;
    public final krd d;
    public final int e;
    public final lk1 f;

    public jk1(lk1 lk1Var, Activity activity, krd krdVar, int i) {
        this.f = lk1Var;
        this.c = activity;
        this.d = krdVar;
        this.e = i;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override
    public final int b() {
        bq7 bq7Var = kq7.w1(this.e).K3;
        if (bq7Var == null) {
            return 0;
        }
        return bq7Var.c.size();
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        kk1 kk1Var = (kk1) pp9Var.a;
        qsd.h(ord.X5, this.d, kk1Var);
        if (i == this.f.e) {
            z = true;
        } else {
            z = false;
        }
        kk1Var.s = z;
        kk1Var.w.g(z, true);
        kk1Var.invalidate();
        bq7 bq7Var = kq7.w1(this.e).K3;
        if (bq7Var != null) {
            ArrayList arrayList = bq7Var.c;
            if (i >= 0 && i < arrayList.size()) {
                kk1Var.a((aq7) arrayList.get(i));
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        return new pp9(new kk1(this.f, this.c));
    }
}
