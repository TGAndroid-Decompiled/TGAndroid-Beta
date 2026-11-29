package defpackage;
public final class nsa implements Runnable {
    public final byte a;
    public final osa b;
    public final int c;

    public nsa(osa osaVar, int i, byte b) {
        this.a = b;
        this.b = osaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        osa osaVar = this.b;
        switch (b) {
            case 0:
                osaVar.post(new nsa(osaVar, i, (byte) 1));
                return;
            default:
                if (i == osaVar.h) {
                    osaVar.f = false;
                    osaVar.d = true;
                    osaVar.b();
                    return;
                }
                return;
        }
    }
}
