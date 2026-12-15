package defpackage;

import java.util.ArrayList;
public final class mtc extends ptc {
    public boolean a = false;
    public int b = 0;
    public final ntc c;

    public mtc(ntc ntcVar) {
        this.c = ntcVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            ptc ptcVar = (ptc) this.c.e;
            if (ptcVar != null) {
                ptcVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        ntc ntcVar = this.c;
        if (i == ((ArrayList) ntcVar.c).size()) {
            ptc ptcVar = (ptc) ntcVar.e;
            if (ptcVar != null) {
                ptcVar.c();
            }
            this.b = 0;
            this.a = false;
            ntcVar.b = false;
        }
    }
}
