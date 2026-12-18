package defpackage;

import org.telegram.ui.ActionBar.e;
public final class paa implements yvc {
    public final byte a;
    public final taa b;

    public paa(taa taaVar, byte b) {
        this.a = b;
        this.b = taaVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        taa taaVar = this.b;
        switch (b) {
            case 0:
                saa saaVar = (saa) obj;
                taaVar.L = null;
                taaVar.I = saaVar;
                if (saaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                taaVar.H = z;
                taaVar.a();
                taaVar.invalidate();
                zrb zrbVar = taaVar.b;
                if (zrbVar != null) {
                    zrbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                saa saaVar2 = taaVar.I;
                if (saaVar2 != null || eVar == null) {
                    saaVar2.c(eVar);
                    return;
                }
                return;
        }
    }
}
