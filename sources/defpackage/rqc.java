package defpackage;

import java.util.ArrayList;
public final class rqc extends uqc {
    public boolean a = false;
    public int b = 0;
    public final sqc c;

    public rqc(sqc sqcVar) {
        this.c = sqcVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            uqc uqcVar = (uqc) this.c.e;
            if (uqcVar != null) {
                uqcVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        sqc sqcVar = this.c;
        if (i == ((ArrayList) sqcVar.c).size()) {
            uqc uqcVar = (uqc) sqcVar.e;
            if (uqcVar != null) {
                uqcVar.c();
            }
            this.b = 0;
            this.a = false;
            sqcVar.b = false;
        }
    }
}
