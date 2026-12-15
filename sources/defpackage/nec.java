package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class nec implements p56, o56 {
    public final afc a;
    public final TL_stories.StoryItem b;
    public final yec c;

    public nec(afc afcVar, TL_stories.StoryItem storyItem, yec yecVar) {
        this.a = afcVar;
        this.b = storyItem;
        this.c = yecVar;
    }

    @Override
    public final void a(String str) {
        bm.f3(new x1b(this.a, this.b, str, this.c, (byte) 18));
    }

    @Override
    public final void k(Exception exc) {
        bm.f3(new ytb(this.a, this.b, this.c, (byte) 10));
    }
}
