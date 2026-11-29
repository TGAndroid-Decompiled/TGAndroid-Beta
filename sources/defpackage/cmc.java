package defpackage;

import java.util.ArrayList;
public final class cmc extends fmc {
    public boolean a = false;
    public int b = 0;
    public final dmc c;

    public cmc(dmc dmcVar) {
        this.c = dmcVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            fmc fmcVar = (fmc) this.c.e;
            if (fmcVar != null) {
                fmcVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        dmc dmcVar = this.c;
        if (i == ((ArrayList) dmcVar.c).size()) {
            fmc fmcVar = (fmc) dmcVar.e;
            if (fmcVar != null) {
                fmcVar.c();
            }
            this.b = 0;
            this.a = false;
            dmcVar.b = false;
        }
    }
}
