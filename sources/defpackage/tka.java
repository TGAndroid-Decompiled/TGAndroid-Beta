package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class tka implements ti7, ed {
    public final eoa a;
    public final TL_stories.StoryItem b;

    public tka(eoa eoaVar, TL_stories.StoryItem storyItem) {
        this.a = eoaVar;
        this.b = storyItem;
    }

    @Override
    public final void a(String str) {
        this.a.y0(this.b, str);
    }

    @Override
    public final void r(hd hdVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        eoa eoaVar = this.a;
        e eVar = eoaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, eoaVar.m1);
        p31.b0(eVar).Q(2131624052, 36, ve6.G(1, "StoriesDeleted", new Object[0])).j();
        eoaVar.E(false);
    }
}
