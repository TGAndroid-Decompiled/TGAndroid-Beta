package defpackage;
public final class o2b implements Runnable {
    public final byte a;
    public final e3b b;

    public o2b(e3b e3bVar, byte b) {
        this.a = b;
        this.b = e3bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e3b e3bVar = this.b;
        switch (b) {
            case 0:
                e3bVar.M1 = true;
                e3bVar.z0(null);
                pm.i3(new o2b(e3bVar, (byte) 1), 240L);
                return;
            case 1:
                e3bVar.dismiss();
                return;
            default:
                t2b t2bVar = e3bVar.r1;
                t2bVar.J = false;
                t2bVar.invalidate();
                return;
        }
    }
}
