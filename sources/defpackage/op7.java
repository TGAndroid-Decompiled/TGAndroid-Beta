package defpackage;

import org.telegram.tgnet.tl.TL_feed;
public final class op7 implements Runnable {
    public final byte a;
    public final hq7 b;
    public final eq7 c;

    public op7(hq7 hq7Var, eq7 eq7Var, byte b) {
        this.a = b;
        this.b = hq7Var;
        this.c = eq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eq7 eq7Var = this.c;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                hq7Var.R0(eq7Var);
                return;
            default:
                hq7Var.getClass();
                eq7Var.H = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = eq7Var.G;
                hq7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new np7(hq7Var, (byte) 1));
                return;
        }
    }
}
