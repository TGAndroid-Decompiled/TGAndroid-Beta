package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class gcb implements Runnable {
    public final byte a;
    public final hcb b;
    public final TL_stories.PeerStories c;

    public gcb(hcb hcbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = hcbVar;
        this.c = peerStories;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        hcb hcbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    hcbVar.l(uh3.n(peerStories.peer), peerStories.stories.get(i));
                }
                return;
            default:
                hcbVar.g(uh3.n(peerStories.peer), peerStories);
                return;
        }
    }
}
