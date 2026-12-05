package defpackage;
public final class m3d implements Runnable {
    public final byte a = 0;
    public final o3d b;
    public final n3d c;
    public final c3d d;

    public m3d(o3d o3dVar, c3d c3dVar, n3d n3dVar) {
        this.b = o3dVar;
        this.d = c3dVar;
        this.c = n3dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c3d c3dVar = this.d;
        n3d n3dVar = this.c;
        o3d o3dVar = this.b;
        switch (b) {
            case 0:
                if (c3dVar != null) {
                    o3dVar.a(n3dVar, c3dVar);
                    return;
                } else if (n3dVar.e != null) {
                    o3dVar.c(n3dVar);
                    return;
                } else {
                    o3dVar.e(n3dVar);
                    return;
                }
            default:
                o3dVar.a(n3dVar, c3dVar);
                return;
        }
    }

    public m3d(o3d o3dVar, n3d n3dVar, c3d c3dVar) {
        this.b = o3dVar;
        this.c = n3dVar;
        this.d = c3dVar;
    }
}
