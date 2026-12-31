package defpackage;

import org.telegram.tgnet.TLObject;
public final class on6 implements Runnable {
    public final byte a;
    public final zn6 b;
    public final jxb c;
    public final TLObject d;

    public on6(zn6 zn6Var, jxb jxbVar, TLObject tLObject, byte b) {
        this.a = b;
        this.b = zn6Var;
        this.c = jxbVar;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        jxb jxbVar = this.c;
        zn6 zn6Var = this.b;
        switch (b) {
            case 0:
                zn6Var.n0(jxbVar, tLObject);
                return;
            default:
                zn6Var.getNotificationCenter().d(new on6(zn6Var, jxbVar, tLObject, (byte) 0));
                return;
        }
    }
}
