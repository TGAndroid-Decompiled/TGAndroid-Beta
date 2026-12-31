package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class ck1 extends mrf {
    public final Activity a;
    public final int b;
    public final int c;
    public final wue d;
    public final ArrayList e = new ArrayList();
    public final dk1 f;

    public ck1(dk1 dk1Var, Activity activity, int i, long j, int i2, wue wueVar) {
        this.f = dk1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = wueVar;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.f.b.K(view);
    }

    @Override
    public final View d(int i) {
        return new bk1(this.f, this.a, i, this.b, this.c, new ze(this, i, (byte) 14), this.d);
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
            return rf6.M0(2131747953, null);
        }
        return rf6.M0(2131747954, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                return ((aff) arrayList.get(i)).A;
            }
            return 1;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        dk1 dk1Var = this.f;
        if (!dk1Var.r.isEmpty()) {
            arrayList.add(aff.F(1));
        }
        if (!dk1Var.s.isEmpty()) {
            arrayList.add(aff.F(0));
        }
    }
}
