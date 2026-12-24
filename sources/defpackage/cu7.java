package defpackage;

import org.telegram.tlgen.TLMethod_feed_readFeed;
public final class cu7 implements Runnable {
    public final byte a;
    public final su7 b;
    public final ou7 c;

    public cu7(su7 su7Var, ou7 ou7Var, byte b) {
        this.a = b;
        this.b = su7Var;
        this.c = ou7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ou7 ou7Var = this.c;
        su7 su7Var = this.b;
        switch (b) {
            case 0:
                su7Var.s1(ou7Var);
                return;
            default:
                su7Var.getClass();
                ou7Var.K = null;
                TLMethod_feed_readFeed tLMethod_feed_readFeed = new TLMethod_feed_readFeed();
                tLMethod_feed_readFeed.max_position = ou7Var.J;
                su7Var.getConnectionsManager().sendRequest(tLMethod_feed_readFeed, new vt7(su7Var, (byte) 1));
                return;
        }
    }
}
