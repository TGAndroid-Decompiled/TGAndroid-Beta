package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class bfb implements Runnable {
    public final byte a;
    public final cfb b;
    public final TL_stories.PeerStories c;

    public bfb(cfb cfbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = cfbVar;
        this.c = peerStories;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        cfb cfbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    cfbVar.l(gi3.n(peerStories.peer), peerStories.stories.get(i));
                }
                return;
            default:
                cfbVar.g(gi3.n(peerStories.peer), peerStories);
                return;
        }
    }
}
