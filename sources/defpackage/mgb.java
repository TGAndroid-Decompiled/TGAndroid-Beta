package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class mgb implements Runnable {
    public final byte a;
    public final ngb b;
    public final TL_stories.PeerStories c;

    public mgb(ngb ngbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = ngbVar;
        this.c = peerStories;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        ngb ngbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    ngbVar.l(si3.n(peerStories.peer), peerStories.stories.get(i));
                }
                return;
            default:
                ngbVar.g(si3.n(peerStories.peer), peerStories);
                return;
        }
    }
}
