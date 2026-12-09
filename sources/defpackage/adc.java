package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class adc implements w46, v46 {
    public final ndc a;
    public final TL_stories.StoryItem b;
    public final ldc c;

    public adc(ndc ndcVar, TL_stories.StoryItem storyItem, ldc ldcVar) {
        this.a = ndcVar;
        this.b = storyItem;
        this.c = ldcVar;
    }

    @Override
    public final void a(String str) {
        bm.f3(new x0b((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override
    public final void l(Exception exc) {
        bm.f3(new izb(this.a, this.b, this.c, (byte) 7));
    }
}
