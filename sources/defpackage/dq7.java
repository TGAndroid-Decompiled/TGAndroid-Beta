package defpackage;

import org.telegram.tgnet.tl.TL_feed;
public final class dq7 implements Runnable {
    public final byte a;
    public final wq7 b;
    public final tq7 c;

    public dq7(wq7 wq7Var, tq7 tq7Var, byte b) {
        this.a = b;
        this.b = wq7Var;
        this.c = tq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tq7 tq7Var = this.c;
        wq7 wq7Var = this.b;
        switch (b) {
            case 0:
                wq7Var.T0(tq7Var);
                return;
            default:
                wq7Var.getClass();
                tq7Var.H = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = tq7Var.G;
                wq7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new cq7(wq7Var, (byte) 1));
                return;
        }
    }
}
