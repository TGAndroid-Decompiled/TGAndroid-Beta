package defpackage;

import java.util.ArrayList;
public final class ktc extends ntc {
    public boolean a = false;
    public int b = 0;
    public final ltc c;

    public ktc(ltc ltcVar) {
        this.c = ltcVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            ntc ntcVar = (ntc) this.c.e;
            if (ntcVar != null) {
                ntcVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        ltc ltcVar = this.c;
        if (i == ((ArrayList) ltcVar.c).size()) {
            ntc ntcVar = (ntc) ltcVar.e;
            if (ntcVar != null) {
                ntcVar.c();
            }
            this.b = 0;
            this.a = false;
            ltcVar.b = false;
        }
    }
}
