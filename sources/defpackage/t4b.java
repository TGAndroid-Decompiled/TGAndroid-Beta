package defpackage;
public final class t4b implements Runnable {
    public final byte a;
    public final p5b b;

    public t4b(p5b p5bVar, byte b) {
        this.a = b;
        this.b = p5bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p5b p5bVar = this.b;
        switch (b) {
            case 0:
                p5bVar.setVisibility(8);
                return;
            default:
                p5bVar.setVisibility(8);
                return;
        }
    }
}
