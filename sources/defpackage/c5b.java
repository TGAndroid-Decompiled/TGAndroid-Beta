package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class c5b extends noc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final rtb e;
    public final long f;
    public pc9 g;
    public d25 h;
    public final ArrayList i = new ArrayList();

    public c5b(Context context, int i, boolean z, long j, int i2, rtb rtbVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = rtbVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        pc9 pc9Var = this.g;
        if (pc9Var != null) {
            pc9Var.K(view);
        }
    }

    @Override
    public final View d(int i) {
        b5b b5bVar = new b5b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            b5bVar.setClipChildren(false);
            b5bVar.setClipToPadding(false);
            pfc pfcVar = b5bVar.a;
            pfcVar.setClipToPadding(false);
            pfcVar.z1(ol.M(12.0f), ol.M(16.0f), false);
            pfcVar.g3.r = false;
            pfcVar.setCaptureSectionsDecoratorAllowed(true);
            pfcVar.setOverScrollMode(0);
            d25 d25Var = this.h;
            if (d25Var != null) {
                d25Var.b(pfcVar);
            }
        }
        return b5bVar;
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
                return of6.M0(2131744561, null);
            }
            return of6.M0(2131744562, null);
        }
        return of6.M0(2131744563, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((bec) arrayList.get(i)).A;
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
            b3b v = b3b.v(i2, this.c);
            arrayList.add(bec.E(0));
            if (v.K(1)) {
                arrayList.add(bec.E(1));
            }
            if (v.K(2)) {
                arrayList.add(bec.E(2));
                return;
            }
            return;
        }
        iu0 g = iu0.g(i2);
        arrayList.add(bec.E(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(bec.E(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(bec.E(2));
        }
    }
}
