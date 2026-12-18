package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class dhb extends h3d {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final f6c e;
    public final long f;
    public en9 g;
    public b95 h;
    public final ArrayList i = new ArrayList();

    public dhb(Context context, int i, boolean z, long j, int i2, f6c f6cVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = f6cVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        en9 en9Var = this.g;
        if (en9Var != null) {
            en9Var.L(view);
        }
    }

    @Override
    public final View d(int i) {
        chb chbVar = new chb(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            chbVar.setClipChildren(false);
            chbVar.setClipToPadding(false);
            qsc qscVar = chbVar.a;
            qscVar.setClipToPadding(false);
            qscVar.z1(cm.M(12.0f), cm.M(16.0f), false);
            qscVar.k3.r = false;
            qscVar.setCaptureSectionsDecoratorAllowed(true);
            qscVar.setOverScrollMode(0);
            b95 b95Var = this.h;
            if (b95Var != null) {
                b95Var.b(qscVar);
            }
        }
        return chbVar;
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
                return on6.M0(2131744442, null);
            }
            return on6.M0(2131744443, null);
        }
        return on6.M0(2131744444, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((zqc) arrayList.get(i)).A;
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
            afb v = afb.v(i2, this.c);
            arrayList.add(zqc.F(0));
            if (v.K(1)) {
                arrayList.add(zqc.F(1));
            }
            if (v.K(2)) {
                arrayList.add(zqc.F(2));
                return;
            }
            return;
        }
        hv0 g = hv0.g(i2);
        arrayList.add(zqc.F(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(zqc.F(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(zqc.F(2));
        }
    }
}
