package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class nac implements c36, b36 {
    public final zac a;
    public final TL_stories.StoryItem b;
    public final xac c;

    public nac(zac zacVar, TL_stories.StoryItem storyItem, xac xacVar) {
        this.a = zacVar;
        this.b = storyItem;
        this.c = xacVar;
    }

    @Override
    public final void a(String str) {
        pl.e3(new aya((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override
    public final void l(Exception exc) {
        pl.e3(new tyb(this.a, this.b, this.c, (byte) 5));
    }
}
