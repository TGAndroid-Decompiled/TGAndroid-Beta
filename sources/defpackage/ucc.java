package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class ucc implements t46, s46 {
    public final hdc a;
    public final TL_stories.StoryItem b;
    public final fdc c;

    public ucc(hdc hdcVar, TL_stories.StoryItem storyItem, fdc fdcVar) {
        this.a = hdcVar;
        this.b = storyItem;
        this.c = fdcVar;
    }

    @Override
    public final void a(String str) {
        am.f3(new p0b((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 17));
    }

    @Override
    public final void r(Exception exc) {
        am.f3(new ezb(this.a, this.b, this.c, (byte) 8));
    }
}
