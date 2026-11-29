package defpackage;

import org.telegram.tgnet.tl.TL_feed;
public final class do7 implements Runnable {
    public final byte a;
    public final qo7 b;
    public final oo7 c;

    public do7(qo7 qo7Var, oo7 oo7Var, byte b) {
        this.a = b;
        this.b = qo7Var;
        this.c = oo7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oo7 oo7Var = this.c;
        qo7 qo7Var = this.b;
        switch (b) {
            case 0:
                qo7Var.x0(oo7Var);
                return;
            default:
                oo7Var.t = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = oo7Var.s;
                qo7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new co7(qo7Var, (byte) 1));
                return;
        }
    }
}
