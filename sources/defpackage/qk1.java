package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class qk1 extends erc {
    public final Activity a;
    public final int b;
    public final int c;
    public final iwb d;
    public final ArrayList e = new ArrayList();
    public final rk1 f;

    public qk1(rk1 rk1Var, Activity activity, int i, long j, int i2, iwb iwbVar) {
        this.f = rk1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = iwbVar;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override
    public final View d(int i) {
        return new pk1(this.f, this.a, i, this.b, this.c, new be(this, i, (byte) 14), this.d);
    }

    @Override
    public final int e() {
        return this.e.size();
    }

    @Override
    public final CharSequence g(int i) {
        int h = h(i);
        if (h != 0) {
            if (h != 1) {
                return "";
            }
            return kh6.M0(2131748087, null);
        }
        return kh6.M0(2131748088, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                return ((sgc) arrayList.get(i)).A;
            }
            return 1;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        rk1 rk1Var = this.f;
        if (!rk1Var.n.isEmpty()) {
            arrayList.add(sgc.E(1));
        }
        if (!rk1Var.r.isEmpty()) {
            arrayList.add(sgc.E(0));
        }
    }
}
