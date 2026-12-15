package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class igb implements Runnable {
    public final byte a;
    public final jgb b;
    public final TL_stories.PeerStories c;

    public igb(jgb jgbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = jgbVar;
        this.c = peerStories;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        jgb jgbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    jgbVar.l(ri3.n(peerStories.peer), peerStories.stories.get(i));
                }
                return;
            default:
                jgbVar.g(ri3.n(peerStories.peer), peerStories);
                return;
        }
    }
}
