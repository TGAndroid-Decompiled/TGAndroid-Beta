package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class uec implements r56, q56 {
    public final hfc a;
    public final TL_stories.StoryItem b;
    public final ffc c;

    public uec(hfc hfcVar, TL_stories.StoryItem storyItem, ffc ffcVar) {
        this.a = hfcVar;
        this.b = storyItem;
        this.c = ffcVar;
    }

    @Override
    public final void a(String str) {
        bm.f3(new a2b(this.a, this.b, str, this.c, (byte) 18));
    }

    @Override
    public final void k(Exception exc) {
        bm.f3(new fub(this.a, this.b, this.c, (byte) 10));
    }
}
