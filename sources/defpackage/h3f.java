package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class h3f implements d66, c66 {
    public final x3f a;
    public final TL_stories.StoryItem b;
    public final v3f c;

    public h3f(x3f x3fVar, TL_stories.StoryItem storyItem, v3f v3fVar) {
        this.a = x3fVar;
        this.b = storyItem;
        this.c = v3fVar;
    }

    @Override
    public final void a(String str) {
        nm.h3(new p1b(this.a, this.b, str, this.c, (byte) 20));
    }

    @Override
    public final void l(Exception exc) {
        nm.h3(new bfb(this.a, this.b, this.c, (byte) 22));
    }
}
