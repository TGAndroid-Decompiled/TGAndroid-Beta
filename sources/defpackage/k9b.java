package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class k9b implements Runnable {
    public final byte a;
    public final l9b b;
    public final TL_stories.PeerStories c;

    public k9b(l9b l9bVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = l9bVar;
        this.c = peerStories;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        l9b l9bVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    l9bVar.l(fh3.n(peerStories.peer), peerStories.stories.get(i));
                }
                return;
            default:
                l9bVar.g(fh3.n(peerStories.peer), peerStories);
                return;
        }
    }
}
