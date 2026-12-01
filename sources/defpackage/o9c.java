package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class o9c implements g26, f26 {
    public final aac a;
    public final TL_stories.StoryItem b;
    public final y9c c;

    public o9c(aac aacVar, TL_stories.StoryItem storyItem, y9c y9cVar) {
        this.a = aacVar;
        this.b = storyItem;
        this.c = y9cVar;
    }

    @Override
    public final void a(String str) {
        gl.d3(new dxa((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override
    public final void o(Exception exc) {
        gl.d3(new gyb(this.a, this.b, this.c, (byte) 4));
    }
}
