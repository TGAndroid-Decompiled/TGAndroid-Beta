package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class qia implements lh7, fe {
    public final zla a;
    public final TL_stories.StoryItem b;

    public qia(zla zlaVar, TL_stories.StoryItem storyItem) {
        this.a = zlaVar;
        this.b = storyItem;
    }

    @Override
    public final void a(String str) {
        this.a.y0(this.b, str);
    }

    @Override
    public final void v(ie ieVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        zla zlaVar = this.a;
        e eVar = zlaVar.y1;
        eVar.getMessagesController().P1().r(arrayList, zlaVar.m1);
        d41.b0(eVar).Q(2131624052, 36, nd6.G(1, "StoriesDeleted", new Object[0])).j();
        zlaVar.E(false);
    }
}
