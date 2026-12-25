package defpackage;
public final class t3b implements Runnable {
    public final byte a;
    public final q4b b;

    public t3b(q4b q4bVar, byte b) {
        this.a = b;
        this.b = q4bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q4b q4bVar = this.b;
        switch (b) {
            case 0:
                q4bVar.setVisibility(8);
                return;
            default:
                q4bVar.setVisibility(8);
                return;
        }
    }
}
