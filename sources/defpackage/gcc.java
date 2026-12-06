package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class gcc implements q36, p36 {
    public final tcc a;
    public final TL_stories.StoryItem b;
    public final rcc c;

    public gcc(tcc tccVar, TL_stories.StoryItem storyItem, rcc rccVar) {
        this.a = tccVar;
        this.b = storyItem;
        this.c = rccVar;
    }

    @Override
    public final void a(String str) {
        ul.e3(new zza((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override
    public final void n(Exception exc) {
        ul.e3(new oyb(this.a, this.b, this.c, (byte) 7));
    }
}
