package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class cib extends g4d {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final z6c e;
    public final long f;
    public xn9 g;
    public ia5 h;
    public final ArrayList i = new ArrayList();

    public cib(Context context, int i, boolean z, long j, int i2, z6c z6cVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = z6cVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        xn9 xn9Var = this.g;
        if (xn9Var != null) {
            xn9Var.L(view);
        }
    }

    @Override
    public final View d(int i) {
        bib bibVar = new bib(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            bibVar.setClipChildren(false);
            bibVar.setClipToPadding(false);
            ptc ptcVar = bibVar.a;
            ptcVar.setClipToPadding(false);
            ptcVar.A1(cn.M(12.0f), cn.M(16.0f), false);
            ptcVar.j3.r = false;
            ptcVar.setCaptureSectionsDecoratorAllowed(true);
            ptcVar.setOverScrollMode(0);
            ia5 ia5Var = this.h;
            if (ia5Var != null) {
                ia5Var.b(ptcVar);
            }
        }
        return bibVar;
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
                return uo6.M0(2131744371, null);
            }
            return uo6.M0(2131744372, null);
        }
        return uo6.M0(2131744373, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((yrc) arrayList.get(i)).A;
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
            zfb v = zfb.v(i2, this.c);
            arrayList.add(yrc.F(0));
            if (v.K(1)) {
                arrayList.add(yrc.F(1));
            }
            if (v.K(2)) {
                arrayList.add(yrc.F(2));
                return;
            }
            return;
        }
        fw0 g = fw0.g(i2);
        arrayList.add(yrc.F(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(yrc.F(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(yrc.F(2));
        }
    }
}
