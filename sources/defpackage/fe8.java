package defpackage;
public final class fe8 implements Runnable {
    public final byte a;
    public final he8 b;
    public final tz c;

    public fe8(he8 he8Var, tz tzVar, byte b) {
        this.a = b;
        this.b = he8Var;
        this.c = tzVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tz tzVar = this.c;
        he8 he8Var = this.b;
        switch (b) {
            case 0:
                he8Var.p(tzVar, true);
                return;
            default:
                he8Var.f.f(new fe8(he8Var, tzVar, (byte) 0));
                return;
        }
    }
}
