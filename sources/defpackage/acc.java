package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class acc implements l36, k36 {
    public final ncc a;
    public final TL_stories.StoryItem b;
    public final lcc c;

    public acc(ncc nccVar, TL_stories.StoryItem storyItem, lcc lccVar) {
        this.a = nccVar;
        this.b = storyItem;
        this.c = lccVar;
    }

    @Override
    public final void a(String str) {
        pl.e3(new qza((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override
    public final void l(Exception exc) {
        pl.e3(new hyb(this.a, this.b, this.c, (byte) 7));
    }
}
