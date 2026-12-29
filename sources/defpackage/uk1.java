package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class uk1 extends ijf {
    public final Activity a;
    public final int b;
    public final int c;
    public final ule d;
    public final ArrayList e = new ArrayList();
    public final vk1 f;

    public uk1(vk1 vk1Var, Activity activity, int i, long j, int i2, ule uleVar) {
        this.f = vk1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = uleVar;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override
    public final View d(int i) {
        return new tk1(this.f, this.a, i, this.b, this.c, new xe(this, i, (byte) 14), this.d);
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
            return fj6.M0(2131747953, null);
        }
        return fj6.M0(2131747954, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                return ((v6f) arrayList.get(i)).A;
            }
            return 1;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        vk1 vk1Var = this.f;
        if (!vk1Var.r.isEmpty()) {
            arrayList.add(v6f.F(1));
        }
        if (!vk1Var.s.isEmpty()) {
            arrayList.add(v6f.F(0));
        }
    }
}
