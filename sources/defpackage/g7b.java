package defpackage;
public final class g7b implements Runnable {
    public final byte a;
    public final h7b b;
    public final int c;

    public g7b(h7b h7bVar, int i, byte b) {
        this.a = b;
        this.b = h7bVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        h7b h7bVar = this.b;
        switch (b) {
            case 0:
                h7bVar.post(new g7b(h7bVar, i, (byte) 1));
                return;
            default:
                if (i == h7bVar.h) {
                    h7bVar.f = false;
                    h7bVar.d = true;
                    h7bVar.b();
                    return;
                }
                return;
        }
    }
}
