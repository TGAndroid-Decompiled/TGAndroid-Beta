package defpackage;
public final class ejb implements Runnable {
    public final byte a;
    public final ujb b;

    public ejb(ujb ujbVar, byte b) {
        this.a = b;
        this.b = ujbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ujb ujbVar = this.b;
        switch (b) {
            case 0:
                ujbVar.M1 = true;
                ujbVar.A0(null);
                cn.h3(new ejb(ujbVar, (byte) 1), 240L);
                return;
            case 1:
                ujbVar.dismiss();
                return;
            default:
                jjb jjbVar = ujbVar.r1;
                jjbVar.J = false;
                jjbVar.invalidate();
                return;
        }
    }
}
