package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class r9c implements h26, g26 {
    public final dac a;
    public final TL_stories.StoryItem b;
    public final bac c;

    public r9c(dac dacVar, TL_stories.StoryItem storyItem, bac bacVar) {
        this.a = dacVar;
        this.b = storyItem;
        this.c = bacVar;
    }

    @Override
    public final void a(String str) {
        gl.d3(new gxa((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override
    public final void o(Exception exc) {
        gl.d3(new jyb(this.a, this.b, this.c, (byte) 4));
    }
}
