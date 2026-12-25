package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class loc implements ec6, dc6 {
    public final yoc a;
    public final TL_stories.StoryItem b;
    public final woc c;

    public loc(yoc yocVar, TL_stories.StoryItem storyItem, woc wocVar) {
        this.a = yocVar;
        this.b = storyItem;
        this.c = wocVar;
    }

    @Override
    public final void a(String str) {
        cn.g3(new bab(this.a, this.b, str, this.c, (byte) 20));
    }

    @Override
    public final void j(Exception exc) {
        cn.g3(new gob(this.a, this.b, this.c, (byte) 20));
    }
}
