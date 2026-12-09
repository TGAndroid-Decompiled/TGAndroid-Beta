package defpackage;

import org.telegram.tgnet.tl.TL_feed;
public final class hs7 implements Runnable {
    public final byte a;
    public final zs7 b;
    public final vs7 c;

    public hs7(zs7 zs7Var, vs7 vs7Var, byte b) {
        this.a = b;
        this.b = zs7Var;
        this.c = vs7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vs7 vs7Var = this.c;
        zs7 zs7Var = this.b;
        switch (b) {
            case 0:
                zs7Var.u1(vs7Var);
                return;
            default:
                zs7Var.getClass();
                vs7Var.I = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = vs7Var.H;
                zs7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new ds7(zs7Var, (byte) 1));
                return;
        }
    }
}
