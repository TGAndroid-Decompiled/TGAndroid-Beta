package defpackage;

import org.telegram.tgnet.tl.TL_feed;
public final class vs7 implements Runnable {
    public final byte a;
    public final nt7 b;
    public final jt7 c;

    public vs7(nt7 nt7Var, jt7 jt7Var, byte b) {
        this.a = b;
        this.b = nt7Var;
        this.c = jt7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jt7 jt7Var = this.c;
        nt7 nt7Var = this.b;
        switch (b) {
            case 0:
                nt7Var.v1(jt7Var);
                return;
            default:
                nt7Var.getClass();
                jt7Var.I = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = jt7Var.H;
                nt7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new rs7(nt7Var, (byte) 1));
                return;
        }
    }
}
