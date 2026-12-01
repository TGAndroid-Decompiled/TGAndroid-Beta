package defpackage;
public final class qua implements Runnable {
    public final byte a;
    public final rua b;
    public final int c;

    public qua(rua ruaVar, int i, byte b) {
        this.a = b;
        this.b = ruaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        rua ruaVar = this.b;
        switch (b) {
            case 0:
                ruaVar.post(new qua(ruaVar, i, (byte) 1));
                return;
            default:
                if (i == ruaVar.h) {
                    ruaVar.f = false;
                    ruaVar.d = true;
                    ruaVar.b();
                    return;
                }
                return;
        }
    }
}
