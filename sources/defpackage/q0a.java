package defpackage;

import org.telegram.ui.ActionBar.e;
public final class q0a implements fkc {
    public final byte a;
    public final u0a b;

    public q0a(u0a u0aVar, byte b) {
        this.a = b;
        this.b = u0aVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        u0a u0aVar = this.b;
        switch (b) {
            case 0:
                t0a t0aVar = (t0a) obj;
                u0aVar.I = null;
                u0aVar.F = t0aVar;
                if (t0aVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                u0aVar.E = z;
                u0aVar.a();
                u0aVar.invalidate();
                khb khbVar = u0aVar.b;
                if (khbVar != null) {
                    khbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                t0a t0aVar2 = u0aVar.F;
                if (t0aVar2 != null || eVar == null) {
                    t0aVar2.c(eVar);
                    return;
                }
                return;
        }
    }
}
