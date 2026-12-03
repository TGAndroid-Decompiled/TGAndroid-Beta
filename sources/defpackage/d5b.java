package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class d5b extends ooc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final stb e;
    public final long f;
    public qc9 g;
    public f25 h;
    public final ArrayList i = new ArrayList();

    public d5b(Context context, int i, boolean z, long j, int i2, stb stbVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = stbVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        qc9 qc9Var = this.g;
        if (qc9Var != null) {
            qc9Var.K(view);
        }
    }

    @Override
    public final View d(int i) {
        c5b c5bVar = new c5b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            c5bVar.setClipChildren(false);
            c5bVar.setClipToPadding(false);
            qfc qfcVar = c5bVar.a;
            qfcVar.setClipToPadding(false);
            qfcVar.z1(pl.M(12.0f), pl.M(16.0f), false);
            qfcVar.g3.r = false;
            qfcVar.setCaptureSectionsDecoratorAllowed(true);
            qfcVar.setOverScrollMode(0);
            f25 f25Var = this.h;
            if (f25Var != null) {
                f25Var.b(qfcVar);
            }
        }
        return c5bVar;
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
                return qf6.M0(2131744558, null);
            }
            return qf6.M0(2131744559, null);
        }
        return qf6.M0(2131744560, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((cec) arrayList.get(i)).A;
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
            c3b v = c3b.v(i2, this.c);
            arrayList.add(cec.E(0));
            if (v.K(1)) {
                arrayList.add(cec.E(1));
            }
            if (v.K(2)) {
                arrayList.add(cec.E(2));
                return;
            }
            return;
        }
        ju0 g = ju0.g(i2);
        arrayList.add(cec.E(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(cec.E(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(cec.E(2));
        }
    }
}
