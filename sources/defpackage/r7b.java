package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class r7b extends uqc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final ewb e;
    public final long f;
    public bf9 g;
    public y35 h;
    public final ArrayList i = new ArrayList();

    public r7b(Context context, int i, boolean z, long j, int i2, ewb ewbVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = ewbVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        bf9 bf9Var = this.g;
        if (bf9Var != null) {
            bf9Var.K(view);
        }
    }

    @Override
    public final View d(int i) {
        q7b q7bVar = new q7b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            q7bVar.setClipChildren(false);
            q7bVar.setClipToPadding(false);
            whc whcVar = q7bVar.a;
            whcVar.setClipToPadding(false);
            whcVar.z1(am.M(12.0f), am.M(16.0f), false);
            whcVar.h3.r = false;
            whcVar.setCaptureSectionsDecoratorAllowed(true);
            whcVar.setOverScrollMode(0);
            y35 y35Var = this.h;
            if (y35Var != null) {
                y35Var.b(whcVar);
            }
        }
        return q7bVar;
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
                return jh6.M0(2131744494, null);
            }
            return jh6.M0(2131744495, null);
        }
        return jh6.M0(2131744496, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((ggc) arrayList.get(i)).A;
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
            o5b v = o5b.v(i2, this.c);
            arrayList.add(ggc.E(0));
            if (v.K(1)) {
                arrayList.add(ggc.E(1));
            }
            if (v.K(2)) {
                arrayList.add(ggc.E(2));
                return;
            }
            return;
        }
        tu0 g = tu0.g(i2);
        arrayList.add(ggc.E(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(ggc.E(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(ggc.E(2));
        }
    }
}
