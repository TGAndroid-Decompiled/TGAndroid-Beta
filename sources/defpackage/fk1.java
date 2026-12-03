package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class fk1 extends ooc {
    public final Activity a;
    public final int b;
    public final int c;
    public final stb d;
    public final ArrayList e = new ArrayList();
    public final gk1 f;

    public fk1(gk1 gk1Var, Activity activity, int i, long j, int i2, stb stbVar) {
        this.f = gk1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = stbVar;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.f.b.K(view);
    }

    @Override
    public final View d(int i) {
        return new ek1(this.f, this.a, i, this.b, this.c, new he(this, i, (byte) 13), this.d);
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
            return qf6.M0(2131748095, null);
        }
        return qf6.M0(2131748096, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                return ((cec) arrayList.get(i)).A;
            }
            return 1;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        gk1 gk1Var = this.f;
        if (!gk1Var.n.isEmpty()) {
            arrayList.add(cec.E(1));
        }
        if (!gk1Var.r.isEmpty()) {
            arrayList.add(cec.E(0));
        }
    }
}
