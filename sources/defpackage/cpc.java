package defpackage;

import java.util.ArrayList;
public final class cpc extends fpc {
    public boolean a = false;
    public int b = 0;
    public final dpc c;

    public cpc(dpc dpcVar) {
        this.c = dpcVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            fpc fpcVar = (fpc) this.c.e;
            if (fpcVar != null) {
                fpcVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        dpc dpcVar = this.c;
        if (i == ((ArrayList) dpcVar.c).size()) {
            fpc fpcVar = (fpc) dpcVar.e;
            if (fpcVar != null) {
                fpcVar.c();
            }
            this.b = 0;
            this.a = false;
            dpcVar.b = false;
        }
    }
}
