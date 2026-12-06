package defpackage;
public final class t3d implements Runnable {
    public final byte a = 0;
    public final v3d b;
    public final u3d c;
    public final j3d d;

    public t3d(v3d v3dVar, j3d j3dVar, u3d u3dVar) {
        this.b = v3dVar;
        this.d = j3dVar;
        this.c = u3dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j3d j3dVar = this.d;
        u3d u3dVar = this.c;
        v3d v3dVar = this.b;
        switch (b) {
            case 0:
                if (j3dVar != null) {
                    v3dVar.a(u3dVar, j3dVar);
                    return;
                } else if (u3dVar.e != null) {
                    v3dVar.c(u3dVar);
                    return;
                } else {
                    v3dVar.e(u3dVar);
                    return;
                }
            default:
                v3dVar.a(u3dVar, j3dVar);
                return;
        }
    }

    public t3d(v3d v3dVar, u3d u3dVar, j3d j3dVar) {
        this.b = v3dVar;
        this.c = u3dVar;
        this.d = j3dVar;
    }
}
