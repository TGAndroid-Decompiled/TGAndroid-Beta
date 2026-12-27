package defpackage;
public final class l4b implements Runnable {
    public final byte a;
    public final i5b b;

    public l4b(i5b i5bVar, byte b) {
        this.a = b;
        this.b = i5bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i5b i5bVar = this.b;
        switch (b) {
            case 0:
                i5bVar.setVisibility(8);
                return;
            default:
                i5bVar.setVisibility(8);
                return;
        }
    }
}
