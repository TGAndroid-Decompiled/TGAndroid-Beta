package defpackage;

import android.view.View;
public final class h4d implements jn9, kn9 {
    public final n4d a;

    public h4d(n4d n4dVar) {
        this.a = n4dVar;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final boolean d(int i, View view) {
        wwc wwcVar = this.a.b;
        if (wwcVar == null) {
            return false;
        }
        return ((Boolean) wwcVar.i(Integer.valueOf(((l4d) view).a.a), view)).booleanValue();
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        n4d n4dVar = this.a;
        m4d m4dVar = n4dVar.H;
        if (m4dVar == null || m4dVar.b()) {
            l4d l4dVar = (l4d) view;
            if (i == n4dVar.J && n4dVar.H != null) {
                return;
            }
            wwc wwcVar = n4dVar.p0;
            if (wwcVar != null && ((Boolean) wwcVar.i(Integer.valueOf(l4dVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            n4dVar.f(l4dVar.a.a, i);
        }
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
