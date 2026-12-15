package defpackage;

import java.util.ArrayList;
public final class itc extends ltc {
    public boolean a = false;
    public int b = 0;
    public final jtc c;

    public itc(jtc jtcVar) {
        this.c = jtcVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            ltc ltcVar = (ltc) this.c.e;
            if (ltcVar != null) {
                ltcVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        jtc jtcVar = this.c;
        if (i == ((ArrayList) jtcVar.c).size()) {
            ltc ltcVar = (ltc) jtcVar.e;
            if (ltcVar != null) {
                ltcVar.c();
            }
            this.b = 0;
            this.a = false;
            jtcVar.b = false;
        }
    }
}
