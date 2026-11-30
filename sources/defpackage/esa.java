package defpackage;
public final class esa implements Runnable {
    public final byte a;
    public final fsa b;
    public final int c;

    public esa(fsa fsaVar, int i, byte b) {
        this.a = b;
        this.b = fsaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fsa fsaVar = this.b;
        switch (b) {
            case 0:
                fsaVar.post(new esa(fsaVar, i, (byte) 1));
                return;
            default:
                if (i == fsaVar.h) {
                    fsaVar.f = false;
                    fsaVar.d = true;
                    fsaVar.b();
                    return;
                }
                return;
        }
    }
}
