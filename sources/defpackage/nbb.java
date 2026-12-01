package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class nbb implements Runnable {
    public final byte a;
    public final obb b;
    public final TL_stories.PeerStories c;

    public nbb(obb obbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = obbVar;
        this.c = peerStories;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        obb obbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    obbVar.l(bh3.n(peerStories.peer), peerStories.stories.get(i));
                }
                return;
            default:
                obbVar.g(bh3.n(peerStories.peer), peerStories);
                return;
        }
    }
}
