package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class uka implements ti7, ed {
    public final foa a;
    public final TL_stories.StoryItem b;

    public uka(foa foaVar, TL_stories.StoryItem storyItem) {
        this.a = foaVar;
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
        foa foaVar = this.a;
        e eVar = foaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, foaVar.m1);
        p31.b0(eVar).Q(2131624052, 36, ue6.G(1, "StoriesDeleted", new Object[0])).j();
        foaVar.E(false);
    }
}
