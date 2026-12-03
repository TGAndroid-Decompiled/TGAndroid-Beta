package defpackage;
public final class f5b implements Runnable {
    public final byte a;
    public final v5b b;

    public f5b(v5b v5bVar, byte b) {
        this.a = b;
        this.b = v5bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v5b v5bVar = this.b;
        switch (b) {
            case 0:
                v5bVar.J1 = true;
                v5bVar.z0(null);
                ol.e3(new f5b(v5bVar, (byte) 1), 240L);
                return;
            case 1:
                v5bVar.dismiss();
                return;
            default:
                k5b k5bVar = v5bVar.o1;
                k5bVar.G = false;
                k5bVar.invalidate();
                return;
        }
    }
}
