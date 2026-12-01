package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class rj1 extends pnc {
    public final Activity a;
    public final int b;
    public final int c;
    public final ysb d;
    public final ArrayList e = new ArrayList();
    public final sj1 f;

    public rj1(sj1 sj1Var, Activity activity, int i, long j, int i2, ysb ysbVar) {
        this.f = sj1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = ysbVar;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override
    public final View d(int i) {
        return new qj1(this.f, this.a, i, this.b, this.c, new yd(this, i, (byte) 13), this.d);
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
            return ve6.M0(2131748098, null);
        }
        return ve6.M0(2131748099, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                return ((fdc) arrayList.get(i)).A;
            }
            return 1;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        sj1 sj1Var = this.f;
        if (!sj1Var.n.isEmpty()) {
            arrayList.add(fdc.E(1));
        }
        if (!sj1Var.r.isEmpty()) {
            arrayList.add(fdc.E(0));
        }
    }
}
