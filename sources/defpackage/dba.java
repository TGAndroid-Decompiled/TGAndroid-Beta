package defpackage;

import org.telegram.ui.ActionBar.e;
public final class dba implements cxc {
    public final byte a;
    public final hba b;

    public dba(hba hbaVar, byte b) {
        this.a = b;
        this.b = hbaVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                gba gbaVar = (gba) obj;
                hbaVar.L = null;
                hbaVar.I = gbaVar;
                if (gbaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                hbaVar.H = z;
                hbaVar.a();
                hbaVar.invalidate();
                dtb dtbVar = hbaVar.b;
                if (dtbVar != null) {
                    dtbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                gba gbaVar2 = hbaVar.I;
                if (gbaVar2 != null || eVar == null) {
                    gbaVar2.c(eVar);
                    return;
                }
                return;
        }
    }
}
