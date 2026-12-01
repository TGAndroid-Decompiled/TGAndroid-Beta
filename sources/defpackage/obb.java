package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class obb implements Runnable {
    public final byte a;
    public final qbb b;
    public final TL_stories.PeerStories c;

    public obb(qbb qbbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = qbbVar;
        this.c = peerStories;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        qbb qbbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    qbbVar.l(bh3.n(peerStories.peer), peerStories.stories.get(i));
                }
                return;
            default:
                qbbVar.g(bh3.n(peerStories.peer), peerStories);
                return;
        }
    }
}
