package defpackage;

import java.util.ArrayList;
public final class e6d extends h6d {
    public boolean a = false;
    public int b = 0;
    public final f6d c;

    public e6d(f6d f6dVar) {
        this.c = f6dVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            h6d h6dVar = (h6d) this.c.e;
            if (h6dVar != null) {
                h6dVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        f6d f6dVar = this.c;
        if (i == ((ArrayList) f6dVar.c).size()) {
            h6d h6dVar = (h6d) f6dVar.e;
            if (h6dVar != null) {
                h6dVar.c();
            }
            this.b = 0;
            this.a = false;
            f6dVar.b = false;
        }
    }
}
