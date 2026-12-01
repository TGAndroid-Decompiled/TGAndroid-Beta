package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class kbb implements Runnable {
    public final byte a;
    public final mbb b;
    public final TL_stories.PeerStories c;

    public kbb(mbb mbbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = mbbVar;
        this.c = peerStories;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        mbb mbbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    mbbVar.l(bh3.n(peerStories.peer), peerStories.stories.get(i));
                }
                return;
            default:
                mbbVar.g(bh3.n(peerStories.peer), peerStories);
                return;
        }
    }
}
