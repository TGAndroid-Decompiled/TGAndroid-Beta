package defpackage;
public final class hsa implements Runnable {
    public final byte a;
    public final osa b;

    public hsa(osa osaVar, byte b) {
        this.a = b;
        this.b = osaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        osa osaVar = this.b;
        switch (b) {
            case 0:
                osaVar.F();
                return;
            default:
                osaVar.X();
                return;
        }
    }
}
