package defpackage;

import org.telegram.tlgen.TLMethod_feed_readFeed;
public final class m08 implements Runnable {
    public final byte a;
    public final c18 b;
    public final y08 c;

    public m08(c18 c18Var, y08 y08Var, byte b) {
        this.a = b;
        this.b = c18Var;
        this.c = y08Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y08 y08Var = this.c;
        c18 c18Var = this.b;
        switch (b) {
            case 0:
                c18Var.z1(y08Var);
                return;
            default:
                c18Var.getClass();
                y08Var.K = null;
                TLMethod_feed_readFeed tLMethod_feed_readFeed = new TLMethod_feed_readFeed();
                tLMethod_feed_readFeed.max_position = y08Var.J;
                c18Var.getConnectionsManager().sendRequest(tLMethod_feed_readFeed, new g08(c18Var, (byte) 1));
                return;
        }
    }
}
