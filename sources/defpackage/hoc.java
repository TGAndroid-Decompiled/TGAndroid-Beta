package defpackage;

import java.util.ArrayList;
public final class hoc extends koc {
    public boolean a = false;
    public int b = 0;
    public final ioc c;

    public hoc(ioc iocVar) {
        this.c = iocVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            koc kocVar = (koc) this.c.e;
            if (kocVar != null) {
                kocVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        ioc iocVar = this.c;
        if (i == ((ArrayList) iocVar.c).size()) {
            koc kocVar = (koc) iocVar.e;
            if (kocVar != null) {
                kocVar.c();
            }
            this.b = 0;
            this.a = false;
            iocVar.b = false;
        }
    }
}
