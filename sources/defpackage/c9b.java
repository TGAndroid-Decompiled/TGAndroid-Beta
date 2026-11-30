package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class c9b implements Runnable {
    public final byte a;
    public final d9b b;
    public final TL_stories.PeerStories c;

    public c9b(d9b d9bVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = d9bVar;
        this.c = peerStories;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        d9b d9bVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    d9bVar.l(fg3.n(peerStories.peer), peerStories.stories.get(i));
                }
                return;
            default:
                d9bVar.g(fg3.n(peerStories.peer), peerStories);
                return;
        }
    }
}
