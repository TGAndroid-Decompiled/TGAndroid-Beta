package defpackage;

import org.telegram.tgnet.TLObject;
public final class tn6 implements Runnable {
    public final byte a;
    public final zn6 b;
    public final kxb c;
    public final jxb d;
    public final TLObject e;
    public final boolean f;

    public tn6(zn6 zn6Var, kxb kxbVar, jxb jxbVar, TLObject tLObject, boolean z, byte b) {
        this.a = b;
        this.b = zn6Var;
        this.c = kxbVar;
        this.d = jxbVar;
        this.e = tLObject;
        this.f = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                zn6 zn6Var = this.b;
                zn6Var.getNotificationCenter().d(new tn6(zn6Var, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                this.b.o0(this.c, this.d, this.e, this.f);
                return;
        }
    }
}
