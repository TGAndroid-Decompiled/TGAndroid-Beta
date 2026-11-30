package defpackage;

import java.util.ArrayList;
public final class rlc extends ulc {
    public boolean a = false;
    public int b = 0;
    public final slc c;

    public rlc(slc slcVar) {
        this.c = slcVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            ulc ulcVar = (ulc) this.c.e;
            if (ulcVar != null) {
                ulcVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        slc slcVar = this.c;
        if (i == ((ArrayList) slcVar.c).size()) {
            ulc ulcVar = (ulc) slcVar.e;
            if (ulcVar != null) {
                ulcVar.c();
            }
            this.b = 0;
            this.a = false;
            slcVar.b = false;
        }
    }
}
