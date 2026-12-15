package defpackage;
public final class okb implements Runnable {
    public final byte a;
    public final ulb b;

    public okb(ulb ulbVar, byte b) {
        this.a = b;
        this.b = ulbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                ulbVar.j0(false);
                ulbVar.f2 = null;
                return;
            default:
                ulbVar.T();
                return;
        }
    }
}
