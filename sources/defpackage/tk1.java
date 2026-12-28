package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class tk1 extends lff {
    public final Activity a;
    public final int b;
    public final int c;
    public final wie d;
    public final ArrayList e = new ArrayList();
    public final uk1 f;

    public tk1(uk1 uk1Var, Activity activity, int i, long j, int i2, wie wieVar) {
        this.f = uk1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = wieVar;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override
    public final View d(int i) {
        return new sk1(this.f, this.a, i, this.b, this.c, new xe(this, i, (byte) 14), this.d);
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
            return ki6.M0(2131747986, null);
        }
        return ki6.M0(2131747987, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                return ((d3f) arrayList.get(i)).A;
            }
            return 1;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        uk1 uk1Var = this.f;
        if (!uk1Var.r.isEmpty()) {
            arrayList.add(d3f.F(1));
        }
        if (!uk1Var.s.isEmpty()) {
            arrayList.add(d3f.F(0));
        }
    }
}
