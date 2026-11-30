package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class f7c implements g06, f06 {
    public final r7c a;
    public final TL_stories.StoryItem b;
    public final p7c c;

    public f7c(r7c r7cVar, TL_stories.StoryItem storyItem, p7c p7cVar) {
        this.a = r7cVar;
        this.b = storyItem;
        this.c = p7cVar;
    }

    @Override
    public final void a(String str) {
        gl.d3(new uua((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override
    public final void l(Exception exc) {
        gl.d3(new nvb(this.a, this.b, this.c, (byte) 5));
    }
}
