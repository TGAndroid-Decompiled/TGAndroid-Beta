package defpackage;

import java.util.ArrayList;
public final class t4d extends w4d {
    public boolean a = false;
    public int b = 0;
    public final u4d c;

    public t4d(u4d u4dVar) {
        this.c = u4dVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            w4d w4dVar = (w4d) this.c.e;
            if (w4dVar != null) {
                w4dVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        u4d u4dVar = this.c;
        if (i == ((ArrayList) u4dVar.c).size()) {
            w4d w4dVar = (w4d) u4dVar.e;
            if (w4dVar != null) {
                w4dVar.c();
            }
            this.b = 0;
            this.a = false;
            u4dVar.b = false;
        }
    }
}
