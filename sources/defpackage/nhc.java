package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class nhc implements g66, f66 {
    public final bic a;
    public final TL_stories.StoryItem b;
    public final zhc c;

    public nhc(bic bicVar, TL_stories.StoryItem storyItem, zhc zhcVar) {
        this.a = bicVar;
        this.b = storyItem;
        this.c = zhcVar;
    }

    @Override
    public final void a(String str) {
        bm.g3(new x3b(this.a, this.b, str, this.c, (byte) 19));
    }

    @Override
    public final void l(Exception exc) {
        bm.g3(new djb(this.a, this.b, this.c, (byte) 18));
    }
}
