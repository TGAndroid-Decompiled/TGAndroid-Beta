package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class nk1 extends gwc {
    public final Activity a;
    public final int b;
    public final int c;
    public final k0c d;
    public final ArrayList e = new ArrayList();
    public final ok1 f;

    public nk1(ok1 ok1Var, Activity activity, int i, long j, int i2, k0c k0cVar) {
        this.f = ok1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = k0cVar;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override
    public final View d(int i) {
        return new mk1(this.f, this.a, i, this.b, this.c, new be(this, i, (byte) 14), this.d);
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
            return wi6.M0(2131748014, null);
        }
        return wi6.M0(2131748015, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                return ((ykc) arrayList.get(i)).A;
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
            arrayList.add(ykc.F(1));
        }
        if (!ok1Var.s.isEmpty()) {
            arrayList.add(ykc.F(0));
        }
    }
}
