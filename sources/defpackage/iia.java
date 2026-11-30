package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class iia implements pg7, ed {
    public final sla a;
    public final TL_stories.StoryItem b;

    public iia(sla slaVar, TL_stories.StoryItem storyItem) {
        this.a = slaVar;
        this.b = storyItem;
    }

    @Override
    public final void a(String str) {
        this.a.y0(this.b, str);
    }

    @Override
    public final void w(hd hdVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        sla slaVar = this.a;
        e eVar = slaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, slaVar.m1);
        e31.b0(eVar).Q(2131624052, 36, sc6.G(1, "StoriesDeleted", new Object[0])).j();
        slaVar.E(false);
    }
}
