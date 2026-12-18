package defpackage;

import java.util.ArrayList;
public final class u3d extends x3d {
    public boolean a = false;
    public int b = 0;
    public final v3d c;

    public u3d(v3d v3dVar) {
        this.c = v3dVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            x3d x3dVar = (x3d) this.c.e;
            if (x3dVar != null) {
                x3dVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        v3d v3dVar = this.c;
        if (i == ((ArrayList) v3dVar.c).size()) {
            x3d x3dVar = (x3d) v3dVar.e;
            if (x3dVar != null) {
                x3dVar.c();
            }
            this.b = 0;
            this.a = false;
            v3dVar.b = false;
        }
    }
}
