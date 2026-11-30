package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class fj1 extends elc {
    public final Activity a;
    public final int b;
    public final int c;
    public final kqb d;
    public final ArrayList e = new ArrayList();
    public final gj1 f;

    public fj1(gj1 gj1Var, Activity activity, int i, long j, int i2, kqb kqbVar) {
        this.f = gj1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = kqbVar;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.f.b.M(view);
    }

    @Override
    public final View d(int i) {
        return new ej1(this.f, this.a, i, this.b, this.c, new yd(this, i, (byte) 13), this.d);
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
            return sc6.M0(2131748098, null);
        }
        return sc6.M0(2131748099, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                return ((tac) arrayList.get(i)).A;
            }
            return 1;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        gj1 gj1Var = this.f;
        if (!gj1Var.n.isEmpty()) {
            arrayList.add(tac.D(1));
        }
        if (!gj1Var.r.isEmpty()) {
            arrayList.add(tac.D(0));
        }
    }
}
