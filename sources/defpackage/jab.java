package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class jab implements Runnable {
    public final byte a;
    public final kab b;
    public final TL_stories.PeerStories c;

    public jab(kab kabVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = kabVar;
        this.c = peerStories;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        kab kabVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    kabVar.l(ig3.n(peerStories.peer), peerStories.stories.get(i));
                }
                return;
            default:
                kabVar.g(ig3.n(peerStories.peer), peerStories);
                return;
        }
    }
}
