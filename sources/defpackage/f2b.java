package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class f2b extends plc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final wqb e;
    public final long f;
    public y99 g;
    public o05 h;
    public final ArrayList i = new ArrayList();

    public f2b(Context context, int i, boolean z, long j, int i2, wqb wqbVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = wqbVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        y99 y99Var = this.g;
        if (y99Var != null) {
            y99Var.M(view);
        }
    }

    @Override
    public final View d(int i) {
        e2b e2bVar = new e2b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            e2bVar.setClipChildren(false);
            e2bVar.setClipToPadding(false);
            scc sccVar = e2bVar.a;
            sccVar.setClipToPadding(false);
            sccVar.u1(hm.L(12.0f), hm.L(16.0f), false);
            sccVar.g3.r = false;
            sccVar.setCaptureSectionsDecoratorAllowed(true);
            sccVar.setOverScrollMode(0);
            o05 o05Var = this.h;
            if (o05Var != null) {
                o05Var.b(sccVar);
            }
        }
        return e2bVar;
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
                return nd6.M0(2131744543, null);
            }
            return nd6.M0(2131744544, null);
        }
        return nd6.M0(2131744545, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((ebc) arrayList.get(i)).A;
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
            e0b v = e0b.v(i2, this.c);
            arrayList.add(ebc.D(0));
            if (v.K(1)) {
                arrayList.add(ebc.D(1));
            }
            if (v.K(2)) {
                arrayList.add(ebc.D(2));
                return;
            }
            return;
        }
        ku0 g = ku0.g(i2);
        arrayList.add(ebc.D(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(ebc.D(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(ebc.D(2));
        }
    }
}
