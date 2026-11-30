package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class m8c implements j16, i16 {
    public final y8c a;
    public final TL_stories.StoryItem b;
    public final w8c c;

    public m8c(y8c y8cVar, TL_stories.StoryItem storyItem, w8c w8cVar) {
        this.a = y8cVar;
        this.b = storyItem;
        this.c = w8cVar;
    }

    @Override
    public final void a(String str) {
        hl.d3(new cwa((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override
    public final void n(Exception exc) {
        hl.d3(new twb(this.a, this.b, this.c, (byte) 5));
    }
}
