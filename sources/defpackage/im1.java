package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class im1 extends g4d {
    public final Activity a;
    public final int b;
    public final int c;
    public final z6c d;
    public final ArrayList e = new ArrayList();
    public final jm1 f;

    public im1(jm1 jm1Var, Activity activity, int i, long j, int i2, z6c z6cVar) {
        this.f = jm1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = z6cVar;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override
    public final View d(int i) {
        return new hm1(this.f, this.a, i, this.b, this.c, new cf(this, i, (byte) 14), this.d);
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
            return uo6.M0(2131747986, null);
        }
        return uo6.M0(2131747987, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                return ((yrc) arrayList.get(i)).A;
            }
            return 1;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        jm1 jm1Var = this.f;
        if (!jm1Var.r.isEmpty()) {
            arrayList.add(yrc.F(1));
        }
        if (!jm1Var.s.isEmpty()) {
            arrayList.add(yrc.F(0));
        }
    }
}
