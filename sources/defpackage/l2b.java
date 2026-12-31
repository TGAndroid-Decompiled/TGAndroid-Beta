package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class l2b extends mrf {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final wue e;
    public final long f;
    public tb9 g;
    public j35 h;
    public final ArrayList i = new ArrayList();

    public l2b(Context context, int i, boolean z, long j, int i2, wue wueVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = wueVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        tb9 tb9Var = this.g;
        if (tb9Var != null) {
            tb9Var.K(view);
        }
    }

    @Override
    public final View d(int i) {
        k2b k2bVar = new k2b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            k2bVar.setClipChildren(false);
            k2bVar.setClipToPadding(false);
            pgf pgfVar = k2bVar.a;
            pgfVar.setClipToPadding(false);
            pgfVar.A1(pm.M(12.0f), pm.M(16.0f), false);
            pgfVar.j3.r = false;
            pgfVar.setCaptureSectionsDecoratorAllowed(true);
            pgfVar.setOverScrollMode(0);
            j35 j35Var = this.h;
            if (j35Var != null) {
                j35Var.b(pgfVar);
            }
        }
        return k2bVar;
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
                return rf6.M0(2131744336, null);
            }
            return rf6.M0(2131744337, null);
        }
        return rf6.M0(2131744338, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((aff) arrayList.get(i)).A;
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
            l0b v = l0b.v(i2, this.c);
            arrayList.add(aff.F(0));
            if (v.K(1)) {
                arrayList.add(aff.F(1));
            }
            if (v.K(2)) {
                arrayList.add(aff.F(2));
                return;
            }
            return;
        }
        qu0 g = qu0.g(i2);
        arrayList.add(aff.F(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(aff.F(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(aff.F(2));
        }
    }
}
