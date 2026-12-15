package defpackage;

import org.telegram.ui.ActionBar.e;
public final class t2a implements qmc {
    public final byte a;
    public final x2a b;

    public t2a(x2a x2aVar, byte b) {
        this.a = b;
        this.b = x2aVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        x2a x2aVar = this.b;
        switch (b) {
            case 0:
                w2a w2aVar = (w2a) obj;
                x2aVar.I = null;
                x2aVar.F = w2aVar;
                if (w2aVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                x2aVar.E = z;
                x2aVar.a();
                x2aVar.invalidate();
                wjb wjbVar = x2aVar.b;
                if (wjbVar != null) {
                    wjbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                w2a w2aVar2 = x2aVar.F;
                if (w2aVar2 != null || eVar == null) {
                    w2aVar2.c(eVar);
                    return;
                }
                return;
        }
    }
}
