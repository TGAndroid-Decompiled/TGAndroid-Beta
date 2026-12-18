package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class onc implements za6, ya6 {
    public final boc a;
    public final TL_stories.StoryItem b;
    public final znc c;

    public onc(boc bocVar, TL_stories.StoryItem storyItem, znc zncVar) {
        this.a = bocVar;
        this.b = storyItem;
        this.c = zncVar;
    }

    @Override
    public final void a(String str) {
        cm.f3(new r9b(this.a, this.b, str, this.c, (byte) 19));
    }

    @Override
    public final void j(Exception exc) {
        cm.f3(new hsb(this.a, this.b, this.c, (byte) 14));
    }
}
