package defpackage;

import android.view.View;
public final class s5d implements jo9, ko9 {
    public final y5d a;

    public s5d(y5d y5dVar) {
        this.a = y5dVar;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final boolean d(int i, View view) {
        eyc eycVar = this.a.b;
        if (eycVar == null) {
            return false;
        }
        return ((Boolean) eycVar.i(Integer.valueOf(((w5d) view).a.a), view)).booleanValue();
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        y5d y5dVar = this.a;
        x5d x5dVar = y5dVar.H;
        if (x5dVar == null || x5dVar.b()) {
            w5d w5dVar = (w5d) view;
            if (i == y5dVar.J && y5dVar.H != null) {
                return;
            }
            eyc eycVar = y5dVar.p0;
            if (eycVar != null && ((Boolean) eycVar.i(Integer.valueOf(w5dVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            y5dVar.f(w5dVar.a.a, i);
        }
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
