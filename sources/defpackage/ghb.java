package defpackage;
public final class ghb implements Runnable {
    public final byte a;
    public final whb b;

    public ghb(whb whbVar, byte b) {
        this.a = b;
        this.b = whbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        whb whbVar = this.b;
        switch (b) {
            case 0:
                whbVar.M1 = true;
                whbVar.y0(null);
                cm.g3(new ghb(whbVar, (byte) 1), 240L);
                return;
            case 1:
                whbVar.dismiss();
                return;
            default:
                lhb lhbVar = whbVar.r1;
                lhbVar.J = false;
                lhbVar.invalidate();
                return;
        }
    }
}
