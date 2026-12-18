package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class ml1 extends h3d {
    public final Activity a;
    public final int b;
    public final int c;
    public final f6c d;
    public final ArrayList e = new ArrayList();
    public final nl1 f;

    public ml1(nl1 nl1Var, Activity activity, int i, long j, int i2, f6c f6cVar) {
        this.f = nl1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = f6cVar;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override
    public final View d(int i) {
        return new ll1(this.f, this.a, i, this.b, this.c, new ce(this, i, (byte) 14), this.d);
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
            return on6.M0(2131748027, null);
        }
        return on6.M0(2131748028, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                return ((zqc) arrayList.get(i)).A;
            }
            return 1;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        nl1 nl1Var = this.f;
        if (!nl1Var.r.isEmpty()) {
            arrayList.add(zqc.F(1));
        }
        if (!nl1Var.s.isEmpty()) {
            arrayList.add(zqc.F(0));
        }
    }
}
