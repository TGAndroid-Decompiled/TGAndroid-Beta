package defpackage;
public final class ara implements Runnable {
    public final byte a;
    public final kua b;
    public final boolean c;

    public ara(kua kuaVar, boolean z, byte b) {
        this.a = b;
        this.b = kuaVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        kua kuaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    kuaVar.a0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    kuaVar.e0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
