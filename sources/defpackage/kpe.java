package defpackage;

import java.util.ArrayList;
public final class kpe extends npe {
    public boolean a = false;
    public int b = 0;
    public final lpe c;

    public kpe(lpe lpeVar) {
        this.c = lpeVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            npe npeVar = (npe) this.c.e;
            if (npeVar != null) {
                npeVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        lpe lpeVar = this.c;
        if (i == ((ArrayList) lpeVar.c).size()) {
            npe npeVar = (npe) lpeVar.e;
            if (npeVar != null) {
                npeVar.c();
            }
            this.b = 0;
            this.a = false;
            lpeVar.b = false;
        }
    }
}
