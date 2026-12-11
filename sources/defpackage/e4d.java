package defpackage;
public final class e4d implements Runnable {
    public final byte a = 1;
    public final g4d b;
    public final f4d c;
    public final u3d d;

    public e4d(g4d g4dVar, u3d u3dVar, f4d f4dVar) {
        this.b = g4dVar;
        this.d = u3dVar;
        this.c = f4dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u3d u3dVar = this.d;
        f4d f4dVar = this.c;
        g4d g4dVar = this.b;
        switch (b) {
            case 0:
                if (u3dVar != null) {
                    g4dVar.a(f4dVar, u3dVar);
                    return;
                } else if (f4dVar.e != null) {
                    g4dVar.c(f4dVar);
                    return;
                } else {
                    g4dVar.e(f4dVar);
                    return;
                }
            default:
                g4dVar.a(f4dVar, u3dVar);
                return;
        }
    }

    public e4d(g4d g4dVar, f4d f4dVar, u3d u3dVar) {
        this.b = g4dVar;
        this.c = f4dVar;
        this.d = u3dVar;
    }
}
