package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class p7c implements b16, a16 {
    public final b8c a;
    public final TL_stories.StoryItem b;
    public final z7c c;

    public p7c(b8c b8cVar, TL_stories.StoryItem storyItem, z7c z7cVar) {
        this.a = b8cVar;
        this.b = storyItem;
        this.c = z7cVar;
    }

    @Override
    public final void a(String str) {
        hm.c3(new gwa(this.a, this.b, str, this.c, (byte) 17));
    }

    @Override
    public final void n(Exception exc) {
        hm.c3(new kza(this.a, this.b, this.c, (byte) 29));
    }
}
