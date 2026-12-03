package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class ek1 extends noc {
    public final Activity a;
    public final int b;
    public final int c;
    public final rtb d;
    public final ArrayList e = new ArrayList();
    public final fk1 f;

    public ek1(fk1 fk1Var, Activity activity, int i, long j, int i2, rtb rtbVar) {
        this.f = fk1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = rtbVar;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.f.b.K(view);
    }

    @Override
    public final View d(int i) {
        return new dk1(this.f, this.a, i, this.b, this.c, new ge(this, i, (byte) 13), this.d);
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
            return of6.M0(2131748095, null);
        }
        return of6.M0(2131748096, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                return ((bec) arrayList.get(i)).A;
            }
            return 1;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        fk1 fk1Var = this.f;
        if (!fk1Var.n.isEmpty()) {
            arrayList.add(bec.E(1));
        }
        if (!fk1Var.r.isEmpty()) {
            arrayList.add(bec.E(0));
        }
    }
}
