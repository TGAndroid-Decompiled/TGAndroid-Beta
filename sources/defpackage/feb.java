package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class feb implements Runnable {
    public final byte a;
    public final heb b;
    public final TL_stories.PeerStories c;

    public feb(heb hebVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = hebVar;
        this.c = peerStories;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        heb hebVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    hebVar.l(ai3.n(peerStories.peer), peerStories.stories.get(i));
                }
                return;
            default:
                hebVar.g(ai3.n(peerStories.peer), peerStories);
                return;
        }
    }
}
