package defpackage;

import org.telegram.tgnet.tl.TL_feed;
public final class rs7 implements Runnable {
    public final byte a;
    public final jt7 b;
    public final ft7 c;

    public rs7(jt7 jt7Var, ft7 ft7Var, byte b) {
        this.a = b;
        this.b = jt7Var;
        this.c = ft7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ft7 ft7Var = this.c;
        jt7 jt7Var = this.b;
        switch (b) {
            case 0:
                jt7Var.v1(ft7Var);
                return;
            default:
                jt7Var.getClass();
                ft7Var.I = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = ft7Var.H;
                jt7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new ns7(jt7Var, (byte) 1));
                return;
        }
    }
}
