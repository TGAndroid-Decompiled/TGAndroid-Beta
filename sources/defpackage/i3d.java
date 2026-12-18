package defpackage;

import android.view.View;
public final class i3d implements qm9, rm9 {
    public final o3d a;

    public i3d(o3d o3dVar) {
        this.a = o3dVar;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final boolean d(int i, View view) {
        svc svcVar = this.a.b;
        if (svcVar == null) {
            return false;
        }
        return ((Boolean) svcVar.i(Integer.valueOf(((m3d) view).a.a), view)).booleanValue();
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        o3d o3dVar = this.a;
        n3d n3dVar = o3dVar.H;
        if (n3dVar == null || n3dVar.b()) {
            m3d m3dVar = (m3d) view;
            if (i == o3dVar.J && o3dVar.H != null) {
                return;
            }
            svc svcVar = o3dVar.p0;
            if (svcVar != null && ((Boolean) svcVar.i(Integer.valueOf(m3dVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            o3dVar.f(m3dVar.a.a, i);
        }
    }

    @Override
    public final void y(View view, float f, float f2) {
    }
}
