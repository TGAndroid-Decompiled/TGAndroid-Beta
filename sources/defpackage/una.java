package defpackage;
public final class una implements Runnable {
    public final byte a;
    public final kra b;
    public final boolean c;

    public una(kra kraVar, boolean z, byte b) {
        this.a = b;
        this.b = kraVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        kra kraVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    kraVar.p0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    kraVar.t0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
