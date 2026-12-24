package defpackage;

import org.telegram.ui.ActionBar.e;
public final class dca implements kyc {
    public final byte a;
    public final hca b;

    public dca(hca hcaVar, byte b) {
        this.a = b;
        this.b = hcaVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        hca hcaVar = this.b;
        switch (b) {
            case 0:
                gca gcaVar = (gca) obj;
                hcaVar.L = null;
                hcaVar.I = gcaVar;
                if (gcaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                hcaVar.H = z;
                hcaVar.a();
                hcaVar.invalidate();
                bub bubVar = hcaVar.b;
                if (bubVar != null) {
                    bubVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                gca gcaVar2 = hcaVar.I;
                if (gcaVar2 != null || eVar == null) {
                    gcaVar2.c(eVar);
                    return;
                }
                return;
        }
    }
}
