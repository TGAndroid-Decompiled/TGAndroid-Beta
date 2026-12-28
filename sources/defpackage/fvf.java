package defpackage;
public final class fvf implements d8f {
    public final byte a;
    public final hvf b;

    public fvf(hvf hvfVar, byte b) {
        this.a = b;
        this.b = hvfVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hvf hvfVar = this.b;
        jvf jvfVar = (jvf) obj;
        switch (b) {
            case 0:
                hvfVar.l = null;
                hvfVar.i = true;
                k2d k2dVar = hvfVar.j;
                if (k2dVar != null) {
                    jvf.o(k2dVar);
                }
                hvfVar.j = jvfVar.c;
                hvfVar.c();
                return;
            default:
                hvfVar.l = null;
                hvfVar.i = true;
                k2d k2dVar2 = hvfVar.j;
                if (k2dVar2 != null) {
                    jvf.o(k2dVar2);
                }
                hvfVar.j = jvfVar.c;
                hvfVar.c();
                return;
        }
    }
}
