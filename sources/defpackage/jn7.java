package defpackage;

import org.telegram.tgnet.tl.TL_feed;
public final class jn7 implements Runnable {
    public final byte a;
    public final zn7 b;
    public final wn7 c;

    public jn7(zn7 zn7Var, wn7 wn7Var, byte b) {
        this.a = b;
        this.b = zn7Var;
        this.c = wn7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wn7 wn7Var = this.c;
        zn7 zn7Var = this.b;
        switch (b) {
            case 0:
                zn7Var.C0(wn7Var);
                return;
            default:
                wn7Var.t = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = wn7Var.s;
                zn7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new in7(zn7Var, (byte) 1));
                return;
        }
    }
}
