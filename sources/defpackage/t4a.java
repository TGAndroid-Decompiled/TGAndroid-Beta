package defpackage;

import org.telegram.ui.ActionBar.e;
public final class t4a implements cqc {
    public final byte a;
    public final x4a b;

    public t4a(x4a x4aVar, byte b) {
        this.a = b;
        this.b = x4aVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        x4a x4aVar = this.b;
        switch (b) {
            case 0:
                w4a w4aVar = (w4a) obj;
                x4aVar.I = null;
                x4aVar.F = w4aVar;
                if (w4aVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                x4aVar.E = z;
                x4aVar.a();
                x4aVar.invalidate();
                gmb gmbVar = x4aVar.b;
                if (gmbVar != null) {
                    gmbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                w4a w4aVar2 = x4aVar.F;
                if (w4aVar2 != null || eVar == null) {
                    w4aVar2.c(eVar);
                    return;
                }
                return;
        }
    }
}
