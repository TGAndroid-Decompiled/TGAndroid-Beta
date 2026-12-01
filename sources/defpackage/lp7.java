package defpackage;

import org.telegram.tgnet.tl.TL_feed;
public final class lp7 implements Runnable {
    public final byte a;
    public final dq7 b;
    public final aq7 c;

    public lp7(dq7 dq7Var, aq7 aq7Var, byte b) {
        this.a = b;
        this.b = dq7Var;
        this.c = aq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aq7 aq7Var = this.c;
        dq7 dq7Var = this.b;
        switch (b) {
            case 0:
                dq7Var.J0(aq7Var);
                return;
            default:
                aq7Var.t = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = aq7Var.s;
                dq7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new kp7(dq7Var, (byte) 1));
                return;
        }
    }
}
