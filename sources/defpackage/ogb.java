package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class ogb implements Runnable {
    public final byte a;
    public final pgb b;
    public final TL_stories.PeerStories c;

    public ogb(pgb pgbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = pgbVar;
        this.c = peerStories;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        pgb pgbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    pgbVar.l(si3.n(peerStories.peer), peerStories.stories.get(i));
                }
                return;
            default:
                pgbVar.g(si3.n(peerStories.peer), peerStories);
                return;
        }
    }
}
