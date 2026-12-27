package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class uib extends xoe {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final krd e;
    public final long f;
    public ro9 g;
    public ea5 h;
    public final ArrayList i = new ArrayList();

    public uib(Context context, int i, boolean z, long j, int i2, krd krdVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = krdVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        ro9 ro9Var = this.g;
        if (ro9Var != null) {
            ro9Var.L(view);
        }
    }

    @Override
    public final View d(int i) {
        tib tibVar = new tib(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            tibVar.setClipChildren(false);
            tibVar.setClipToPadding(false);
            cee ceeVar = tibVar.a;
            ceeVar.setClipToPadding(false);
            ceeVar.A1(an.M(12.0f), an.M(16.0f), false);
            ceeVar.j3.r = false;
            ceeVar.setCaptureSectionsDecoratorAllowed(true);
            ceeVar.setOverScrollMode(0);
            ea5 ea5Var = this.h;
            if (ea5Var != null) {
                ea5Var.b(ceeVar);
            }
        }
        return tibVar;
    }

    @Override
    public final int e() {
        return this.i.size();
    }

    @Override
    public final CharSequence g(int i) {
        int h = h(i);
        if (h != 0) {
            if (h != 1) {
                if (h != 2) {
                    return "";
                }
                return qo6.M0(2131744371, null);
            }
            return qo6.M0(2131744372, null);
        }
        return qo6.M0(2131744373, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((lce) arrayList.get(i)).A;
            }
            return 0;
        }
        return 0;
    }

    public final void i() {
        ArrayList arrayList = this.i;
        arrayList.clear();
        long j = this.f;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i == 0) {
            sgb v = sgb.v(i2, this.c);
            arrayList.add(lce.F(0));
            if (v.K(1)) {
                arrayList.add(lce.F(1));
            }
            if (v.K(2)) {
                arrayList.add(lce.F(2));
                return;
            }
            return;
        }
        bw0 g = bw0.g(i2);
        arrayList.add(lce.F(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(lce.F(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(lce.F(2));
        }
    }
}
