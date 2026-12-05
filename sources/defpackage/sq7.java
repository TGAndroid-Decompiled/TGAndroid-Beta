package defpackage;

import org.telegram.tgnet.tl.TL_feed;
public final class sq7 implements Runnable {
    public final byte a;
    public final lr7 b;
    public final hr7 c;

    public sq7(lr7 lr7Var, hr7 hr7Var, byte b) {
        this.a = b;
        this.b = lr7Var;
        this.c = hr7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hr7 hr7Var = this.c;
        lr7 lr7Var = this.b;
        switch (b) {
            case 0:
                lr7Var.o1(hr7Var);
                return;
            default:
                lr7Var.getClass();
                hr7Var.I = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = hr7Var.H;
                lr7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new oq7(lr7Var, (byte) 1));
                return;
        }
    }
}
