package defpackage;
public final class d9b implements Runnable {
    public final byte a;
    public final e9b b;
    public final int c;

    public d9b(e9b e9bVar, int i, byte b) {
        this.a = b;
        this.b = e9bVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        e9b e9bVar = this.b;
        switch (b) {
            case 0:
                e9bVar.post(new d9b(e9bVar, i, (byte) 1));
                return;
            default:
                if (i == e9bVar.h) {
                    e9bVar.f = false;
                    e9bVar.d = true;
                    e9bVar.b();
                    return;
                }
                return;
        }
    }
}
