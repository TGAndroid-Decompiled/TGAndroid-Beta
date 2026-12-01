package defpackage;

import org.telegram.tgnet.tl.TL_feed;
public final class mp7 implements Runnable {
    public final byte a;
    public final gq7 b;
    public final dq7 c;

    public mp7(gq7 gq7Var, dq7 dq7Var, byte b) {
        this.a = b;
        this.b = gq7Var;
        this.c = dq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dq7 dq7Var = this.c;
        gq7 gq7Var = this.b;
        switch (b) {
            case 0:
                gq7Var.L0(dq7Var);
                return;
            default:
                dq7Var.u = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = dq7Var.t;
                gq7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new lp7(gq7Var, (byte) 1));
                return;
        }
    }
}
