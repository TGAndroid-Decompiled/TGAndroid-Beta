package defpackage;

import org.telegram.tgnet.tl.TL_feed;
public final class mo7 implements Runnable {
    public final byte a;
    public final ep7 b;
    public final bp7 c;

    public mo7(ep7 ep7Var, bp7 bp7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = bp7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bp7 bp7Var = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.J0(bp7Var);
                return;
            default:
                bp7Var.t = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = bp7Var.s;
                ep7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new lo7(ep7Var, (byte) 1));
                return;
        }
    }
}
