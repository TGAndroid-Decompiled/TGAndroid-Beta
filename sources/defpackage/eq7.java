package defpackage;

import org.telegram.tgnet.tl.TL_feed;
public final class eq7 implements Runnable {
    public final byte a;
    public final xq7 b;
    public final uq7 c;

    public eq7(xq7 xq7Var, uq7 uq7Var, byte b) {
        this.a = b;
        this.b = xq7Var;
        this.c = uq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uq7 uq7Var = this.c;
        xq7 xq7Var = this.b;
        switch (b) {
            case 0:
                xq7Var.T0(uq7Var);
                return;
            default:
                xq7Var.getClass();
                uq7Var.H = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = uq7Var.G;
                xq7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new dq7(xq7Var, (byte) 1));
                return;
        }
    }
}
