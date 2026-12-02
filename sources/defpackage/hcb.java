package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class hcb implements Runnable {
    public final byte a;
    public final icb b;
    public final TL_stories.PeerStories c;

    public hcb(icb icbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = icbVar;
        this.c = peerStories;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        icb icbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    icbVar.l(uh3.n(peerStories.peer), peerStories.stories.get(i));
                }
                return;
            default:
                icbVar.g(uh3.n(peerStories.peer), peerStories);
                return;
        }
    }
}
