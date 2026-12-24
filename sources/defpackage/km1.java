package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class km1 extends r5d {
    public final Activity a;
    public final int b;
    public final int c;
    public final h8c d;
    public final ArrayList e = new ArrayList();
    public final lm1 f;

    public km1(lm1 lm1Var, Activity activity, int i, long j, int i2, h8c h8cVar) {
        this.f = lm1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = h8cVar;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override
    public final View d(int i) {
        return new jm1(this.f, this.a, i, this.b, this.c, new cf(this, i, (byte) 14), this.d);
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
            return xo6.M0(2131747983, null);
        }
        return xo6.M0(2131747984, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                return ((htc) arrayList.get(i)).A;
            }
            return 1;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        lm1 lm1Var = this.f;
        if (!lm1Var.r.isEmpty()) {
            arrayList.add(htc.F(1));
        }
        if (!lm1Var.s.isEmpty()) {
            arrayList.add(htc.F(0));
        }
    }
}
