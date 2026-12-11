package defpackage;

import org.telegram.tgnet.tl.TL_feed;
public final class ur7 implements Runnable {
    public final byte a;
    public final ms7 b;
    public final is7 c;

    public ur7(ms7 ms7Var, is7 is7Var, byte b) {
        this.a = b;
        this.b = ms7Var;
        this.c = is7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        is7 is7Var = this.c;
        ms7 ms7Var = this.b;
        switch (b) {
            case 0:
                ms7Var.w1(is7Var);
                return;
            default:
                ms7Var.getClass();
                is7Var.I = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = is7Var.H;
                ms7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new qr7(ms7Var, (byte) 1));
                return;
        }
    }
}
