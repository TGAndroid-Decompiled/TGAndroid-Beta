package defpackage;
public final class i1b implements Runnable {
    public final byte a;
    public final j1b b;
    public final int c;

    public i1b(j1b j1bVar, int i, byte b) {
        this.a = b;
        this.b = j1bVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        j1b j1bVar = this.b;
        switch (b) {
            case 0:
                j1bVar.post(new i1b(j1bVar, i, (byte) 1));
                return;
            default:
                if (i == j1bVar.h) {
                    j1bVar.f = false;
                    j1bVar.d = true;
                    j1bVar.b();
                    return;
                }
                return;
        }
    }
}
