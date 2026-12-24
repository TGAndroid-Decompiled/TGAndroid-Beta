package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class upc implements hc6, gc6 {
    public final hqc a;
    public final TL_stories.StoryItem b;
    public final fqc c;

    public upc(hqc hqcVar, TL_stories.StoryItem storyItem, fqc fqcVar) {
        this.a = hqcVar;
        this.b = storyItem;
        this.c = fqcVar;
    }

    @Override
    public final void a(String str) {
        cn.g3(new bbb(this.a, this.b, str, this.c, (byte) 20));
    }

    @Override
    public final void j(Exception exc) {
        cn.g3(new fpb(this.a, this.b, this.c, (byte) 21));
    }
}
