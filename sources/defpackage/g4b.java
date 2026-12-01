package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class g4b extends mnc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final vsb e;
    public final long f;
    public vb9 g;
    public j15 h;
    public final ArrayList i = new ArrayList();

    public g4b(Context context, int i, boolean z, long j, int i2, vsb vsbVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = vsbVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        vb9 vb9Var = this.g;
        if (vb9Var != null) {
            vb9Var.L(view);
        }
    }

    @Override
    public final View d(int i) {
        f4b f4bVar = new f4b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            f4bVar.setClipChildren(false);
            f4bVar.setClipToPadding(false);
            qec qecVar = f4bVar.a;
            qecVar.setClipToPadding(false);
            qecVar.y1(gl.M(12.0f), gl.M(16.0f), false);
            qecVar.g3.r = false;
            qecVar.setCaptureSectionsDecoratorAllowed(true);
            qecVar.setOverScrollMode(0);
            j15 j15Var = this.h;
            if (j15Var != null) {
                j15Var.b(qecVar);
            }
        }
        return f4bVar;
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
                return ue6.M0(2131744567, null);
            }
            return ue6.M0(2131744568, null);
        }
        return ue6.M0(2131744569, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((cdc) arrayList.get(i)).A;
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
            f2b v = f2b.v(i2, this.c);
            arrayList.add(cdc.D(0));
            if (v.K(1)) {
                arrayList.add(cdc.D(1));
            }
            if (v.K(2)) {
                arrayList.add(cdc.D(2));
                return;
            }
            return;
        }
        wt0 g = wt0.g(i2);
        arrayList.add(cdc.D(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(cdc.D(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(cdc.D(2));
        }
    }
}
