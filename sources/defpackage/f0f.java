package defpackage;
public final class f0f implements Runnable {
    public final byte a;
    public final l0f b;

    public f0f(l0f l0fVar, byte b) {
        this.a = b;
        this.b = l0fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l0f l0fVar = this.b;
        switch (b) {
            case 0:
                l0fVar.b(false);
                return;
            case 1:
                l0fVar.c();
                return;
            default:
                l0fVar.b(false);
                return;
        }
    }
}
