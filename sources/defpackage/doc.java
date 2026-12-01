package defpackage;

import java.util.ArrayList;
public final class doc extends goc {
    public boolean a = false;
    public int b = 0;
    public final eoc c;

    public doc(eoc eocVar) {
        this.c = eocVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            goc gocVar = (goc) this.c.e;
            if (gocVar != null) {
                gocVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        eoc eocVar = this.c;
        if (i == ((ArrayList) eocVar.c).size()) {
            goc gocVar = (goc) eocVar.e;
            if (gocVar != null) {
                gocVar.c();
            }
            this.b = 0;
            this.a = false;
            eocVar.b = false;
        }
    }
}
