package defpackage;
public final class cya implements Runnable {
    public final byte a;
    public final dya b;
    public final int c;

    public cya(dya dyaVar, int i, byte b) {
        this.a = b;
        this.b = dyaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        dya dyaVar = this.b;
        switch (b) {
            case 0:
                dyaVar.post(new cya(dyaVar, i, (byte) 1));
                return;
            default:
                if (i == dyaVar.h) {
                    dyaVar.f = false;
                    dyaVar.d = true;
                    dyaVar.b();
                    return;
                }
                return;
        }
    }
}
