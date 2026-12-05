package defpackage;
public final class mma implements Runnable {
    public final byte a;
    public final bqa b;
    public final boolean c;

    public mma(bqa bqaVar, boolean z, byte b) {
        this.a = b;
        this.b = bqaVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        bqa bqaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    bqaVar.p0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    bqaVar.t0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
