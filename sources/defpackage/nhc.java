package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class nhc implements g66, f66 {
    public final aic a;
    public final TL_stories.StoryItem b;
    public final yhc c;

    public nhc(aic aicVar, TL_stories.StoryItem storyItem, yhc yhcVar) {
        this.a = aicVar;
        this.b = storyItem;
        this.c = yhcVar;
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
