package defpackage;

import java.util.ArrayList;
public final class twc extends wwc {
    public boolean a = false;
    public int b = 0;
    public final uwc c;

    public twc(uwc uwcVar) {
        this.c = uwcVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            wwc wwcVar = (wwc) this.c.e;
            if (wwcVar != null) {
                wwcVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        uwc uwcVar = this.c;
        if (i == ((ArrayList) uwcVar.c).size()) {
            wwc wwcVar = (wwc) uwcVar.e;
            if (wwcVar != null) {
                wwcVar.c();
            }
            this.b = 0;
            this.a = false;
            uwcVar.b = false;
        }
    }
}
