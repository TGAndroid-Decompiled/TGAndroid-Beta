package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class k9b extends zsc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final cyb e;
    public final long f;
    public jg9 g;
    public o45 h;
    public final ArrayList i = new ArrayList();

    public k9b(Context context, int i, boolean z, long j, int i2, cyb cybVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = cybVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        jg9 jg9Var = this.g;
        if (jg9Var != null) {
            jg9Var.L(view);
        }
    }

    @Override
    public final View d(int i) {
        j9b j9bVar = new j9b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            j9bVar.setClipChildren(false);
            j9bVar.setClipToPadding(false);
            akc akcVar = j9bVar.a;
            akcVar.setClipToPadding(false);
            akcVar.z1(bm.M(12.0f), bm.M(16.0f), false);
            akcVar.h3.r = false;
            akcVar.setCaptureSectionsDecoratorAllowed(true);
            akcVar.setOverScrollMode(0);
            o45 o45Var = this.h;
            if (o45Var != null) {
                o45Var.b(akcVar);
            }
        }
        return j9bVar;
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
                return ki6.M0(2131744478, null);
            }
            return ki6.M0(2131744479, null);
        }
        return ki6.M0(2131744480, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((kic) arrayList.get(i)).A;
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
            g7b v = g7b.v(i2, this.c);
            arrayList.add(kic.F(0));
            if (v.K(1)) {
                arrayList.add(kic.F(1));
            }
            if (v.K(2)) {
                arrayList.add(kic.F(2));
                return;
            }
            return;
        }
        tu0 g = tu0.g(i2);
        arrayList.add(kic.F(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(kic.F(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(kic.F(2));
        }
    }
}
