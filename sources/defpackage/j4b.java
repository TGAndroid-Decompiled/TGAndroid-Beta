package defpackage;
public final class j4b implements Runnable {
    public final byte a;
    public final z4b b;

    public j4b(z4b z4bVar, byte b) {
        this.a = b;
        this.b = z4bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z4b z4bVar = this.b;
        switch (b) {
            case 0:
                z4bVar.J1 = true;
                z4bVar.z0(null);
                gl.e3(new j4b(z4bVar, (byte) 1), 240L);
                return;
            case 1:
                z4bVar.dismiss();
                return;
            default:
                o4b o4bVar = z4bVar.o1;
                o4bVar.G = false;
                o4bVar.invalidate();
                return;
        }
    }
}
