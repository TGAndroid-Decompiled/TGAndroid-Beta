package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class em1 extends xoe {
    public final Activity a;
    public final int b;
    public final int c;
    public final krd d;
    public final ArrayList e = new ArrayList();
    public final fm1 f;

    public em1(fm1 fm1Var, Activity activity, int i, long j, int i2, krd krdVar) {
        this.f = fm1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = krdVar;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override
    public final View d(int i) {
        return new dm1(this.f, this.a, i, this.b, this.c, new bf(this, i, (byte) 14), this.d);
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
            return qo6.M0(2131747986, null);
        }
        return qo6.M0(2131747987, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                return ((lce) arrayList.get(i)).A;
            }
            return 1;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        fm1 fm1Var = this.f;
        if (!fm1Var.r.isEmpty()) {
            arrayList.add(lce.F(1));
        }
        if (!fm1Var.s.isEmpty()) {
            arrayList.add(lce.F(0));
        }
    }
}
