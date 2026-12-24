package defpackage;
public final class m4d implements Runnable {
    public final byte a;
    public final n4d b;

    public m4d(n4d n4dVar, byte b) {
        this.a = b;
        this.b = n4dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n4d n4dVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new m4d(n4dVar, (byte) 1));
                return;
            default:
                n4dVar.a();
                return;
        }
    }
}
