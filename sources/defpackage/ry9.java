package defpackage;
public final class ry9 implements Runnable {
    public final byte a;
    public final b0a b;
    public final int c;

    public ry9(b0a b0aVar, int i, byte b) {
        this.a = b;
        this.b = b0aVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        b0a b0aVar = this.b;
        switch (b) {
            case 0:
                b0aVar.m4(i);
                return;
            case 1:
                b0aVar.l4(i);
                return;
            case 2:
                b0aVar.n4(i);
                return;
            default:
                b0aVar.scrollBy(0, i);
                return;
        }
    }
}
