package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class nk1 extends uqc {
    public final Activity a;
    public final int b;
    public final int c;
    public final ewb d;
    public final ArrayList e = new ArrayList();
    public final ok1 f;

    public nk1(ok1 ok1Var, Activity activity, int i, long j, int i2, ewb ewbVar) {
        this.f = ok1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = ewbVar;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.f.b.K(view);
    }

    @Override
    public final View d(int i) {
        return new mk1(this.f, this.a, i, this.b, this.c, new ae(this, i, (byte) 14), this.d);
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
            return jh6.M0(2131748079, null);
        }
        return jh6.M0(2131748080, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                return ((ggc) arrayList.get(i)).A;
            }
            return 1;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ok1 ok1Var = this.f;
        if (!ok1Var.r.isEmpty()) {
            arrayList.add(ggc.E(1));
        }
        if (!ok1Var.s.isEmpty()) {
            arrayList.add(ggc.E(0));
        }
    }
}
