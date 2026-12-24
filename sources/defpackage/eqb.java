package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class eqb implements Runnable {
    public final byte a;
    public final fqb b;
    public final TL_stories.PeerStories c;

    public eqb(fqb fqbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = fqbVar;
        this.c = peerStories;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        fqb fqbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    fqbVar.l(km3.n(peerStories.peer), peerStories.stories.get(i));
                }
                return;
            default:
                fqbVar.g(km3.n(peerStories.peer), peerStories);
                return;
        }
    }
}
