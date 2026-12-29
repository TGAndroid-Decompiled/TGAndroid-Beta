package defpackage;
public final class dpa implements Runnable {
    public final byte a;
    public final fpa b;

    public dpa(fpa fpaVar, byte b) {
        this.a = b;
        this.b = fpaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fpa fpaVar = this.b;
        switch (b) {
            case 0:
                fpaVar.post(new dpa(fpaVar, (byte) 1));
                return;
            default:
                fpaVar.f0.N0 = true;
                fpaVar.L.clear();
                fpaVar.M.clear();
                fpaVar.N.clear();
                fpaVar.invalidate();
                return;
        }
    }
}
