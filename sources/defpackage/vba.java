package defpackage;

import org.telegram.ui.ActionBar.e;
public final class vba implements qhe {
    public final byte a;
    public final zba b;

    public vba(zba zbaVar, byte b) {
        this.a = b;
        this.b = zbaVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        zba zbaVar = this.b;
        switch (b) {
            case 0:
                yba ybaVar = (yba) obj;
                zbaVar.L = null;
                zbaVar.I = ybaVar;
                if (ybaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                zbaVar.H = z;
                zbaVar.a();
                zbaVar.invalidate();
                utb utbVar = zbaVar.b;
                if (utbVar != null) {
                    utbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                yba ybaVar2 = zbaVar.I;
                if (ybaVar2 != null || eVar == null) {
                    ybaVar2.c(eVar);
                    return;
                }
                return;
        }
    }
}
