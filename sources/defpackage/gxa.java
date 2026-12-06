package defpackage;
public final class gxa implements Runnable {
    public final byte a;
    public final hxa b;
    public final int c;

    public gxa(hxa hxaVar, int i, byte b) {
        this.a = b;
        this.b = hxaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hxa hxaVar = this.b;
        switch (b) {
            case 0:
                hxaVar.post(new gxa(hxaVar, i, (byte) 1));
                return;
            default:
                if (i == hxaVar.h) {
                    hxaVar.f = false;
                    hxaVar.d = true;
                    hxaVar.b();
                    return;
                }
                return;
        }
    }
}
