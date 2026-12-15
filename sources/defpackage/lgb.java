package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class lgb implements Runnable {
    public final byte a;
    public final mgb b;
    public final TL_stories.PeerStories c;

    public lgb(mgb mgbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = mgbVar;
        this.c = peerStories;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        mgb mgbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    mgbVar.l(si3.n(peerStories.peer), peerStories.stories.get(i));
                }
                return;
            default:
                mgbVar.g(si3.n(peerStories.peer), peerStories);
                return;
        }
    }
}
