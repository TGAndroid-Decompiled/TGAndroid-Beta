package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class fob implements Runnable {
    public final byte a;
    public final gob b;
    public final TL_stories.PeerStories c;

    public fob(gob gobVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = gobVar;
        this.c = peerStories;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        gob gobVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    gobVar.l(gl3.n(peerStories.peer), peerStories.stories.get(i));
                }
                return;
            default:
                gobVar.g(gl3.n(peerStories.peer), peerStories);
                return;
        }
    }
}
