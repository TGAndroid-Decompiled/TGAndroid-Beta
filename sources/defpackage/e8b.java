package defpackage;
public final class e8b implements Runnable {
    public final byte a;
    public final f8b b;
    public final int c;

    public e8b(f8b f8bVar, int i, byte b) {
        this.a = b;
        this.b = f8bVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        f8b f8bVar = this.b;
        switch (b) {
            case 0:
                f8bVar.post(new e8b(f8bVar, i, (byte) 1));
                return;
            default:
                if (i == f8bVar.h) {
                    f8bVar.f = false;
                    f8bVar.d = true;
                    f8bVar.b();
                    return;
                }
                return;
        }
    }
}
