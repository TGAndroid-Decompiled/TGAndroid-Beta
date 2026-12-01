package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class u9c implements g26, f26 {
    public final gac a;
    public final TL_stories.StoryItem b;
    public final eac c;

    public u9c(gac gacVar, TL_stories.StoryItem storyItem, eac eacVar) {
        this.a = gacVar;
        this.b = storyItem;
        this.c = eacVar;
    }

    @Override
    public final void a(String str) {
        gl.d3(new hxa((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override
    public final void l(Exception exc) {
        gl.d3(new byb(this.a, this.b, this.c, (byte) 5));
    }
}
