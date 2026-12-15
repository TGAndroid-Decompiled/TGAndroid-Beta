package defpackage;

import org.telegram.tgnet.tl.TL_feed;
public final class us7 implements Runnable {
    public final byte a;
    public final mt7 b;
    public final it7 c;

    public us7(mt7 mt7Var, it7 it7Var, byte b) {
        this.a = b;
        this.b = mt7Var;
        this.c = it7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        it7 it7Var = this.c;
        mt7 mt7Var = this.b;
        switch (b) {
            case 0:
                mt7Var.v1(it7Var);
                return;
            default:
                mt7Var.getClass();
                it7Var.I = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = it7Var.H;
                mt7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new qs7(mt7Var, (byte) 1));
                return;
        }
    }
}
