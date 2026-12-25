package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class fpb implements Runnable {
    public final byte a;
    public final gpb b;
    public final TL_stories.PeerStories c;

    public fpb(gpb gpbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = gpbVar;
        this.c = peerStories;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        gpb gpbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    gpbVar.l(im3.n(peerStories.peer), peerStories.stories.get(i));
                }
                return;
            default:
                gpbVar.g(im3.n(peerStories.peer), peerStories);
                return;
        }
    }
}
