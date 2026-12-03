package defpackage;
public final class fla implements Runnable {
    public final byte a;
    public final uoa b;
    public final boolean c;

    public fla(uoa uoaVar, boolean z, byte b) {
        this.a = b;
        this.b = uoaVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        uoa uoaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    uoaVar.p0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    uoaVar.t0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
