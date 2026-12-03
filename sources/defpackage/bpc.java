package defpackage;

import java.util.ArrayList;
public final class bpc extends epc {
    public boolean a = false;
    public int b = 0;
    public final cpc c;

    public bpc(cpc cpcVar) {
        this.c = cpcVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            epc epcVar = (epc) this.c.e;
            if (epcVar != null) {
                epcVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        cpc cpcVar = this.c;
        if (i == ((ArrayList) cpcVar.c).size()) {
            epc epcVar = (epc) cpcVar.e;
            if (epcVar != null) {
                epcVar.c();
            }
            this.b = 0;
            this.a = false;
            cpcVar.b = false;
        }
    }
}
