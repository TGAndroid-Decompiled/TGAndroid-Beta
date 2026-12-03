package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class mac implements a36, z26 {
    public final yac a;
    public final TL_stories.StoryItem b;
    public final wac c;

    public mac(yac yacVar, TL_stories.StoryItem storyItem, wac wacVar) {
        this.a = yacVar;
        this.b = storyItem;
        this.c = wacVar;
    }

    @Override
    public final void a(String str) {
        ol.d3(new zxa((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override
    public final void l(Exception exc) {
        ol.d3(new tyb(this.a, this.b, this.c, (byte) 5));
    }
}
