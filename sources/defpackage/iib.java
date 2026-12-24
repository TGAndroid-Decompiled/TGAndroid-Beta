package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class iib implements Runnable {
    public final byte a;
    public final jib b;
    public final TL_stories.PeerStories c;

    public iib(jib jibVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = jibVar;
        this.c = peerStories;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        jib jibVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    jibVar.l(qi3.n(peerStories.peer), peerStories.stories.get(i));
                }
                return;
            default:
                jibVar.g(qi3.n(peerStories.peer), peerStories);
                return;
        }
    }
}
