package defpackage;
public final class epf implements Runnable {
    public final byte a;
    public final hpf b;

    public epf(hpf hpfVar, byte b) {
        this.a = b;
        this.b = hpfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hpf hpfVar = this.b;
        switch (b) {
            case 0:
                hpfVar.i();
                return;
            default:
                Runnable runnable = hpfVar.g0;
                hpfVar.g0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
