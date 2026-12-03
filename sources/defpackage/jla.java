package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class jla implements mj7, md {
    public final toa a;
    public final TL_stories.StoryItem b;

    public jla(toa toaVar, TL_stories.StoryItem storyItem) {
        this.a = toaVar;
        this.b = storyItem;
    }

    @Override
    public final void a(String str) {
        this.a.y0(this.b, str);
    }

    @Override
    public final void n(pd pdVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        toa toaVar = this.a;
        e eVar = toaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, toaVar.m1);
        b41.b0(eVar).Q(2131624052, 36, of6.G(1, "StoriesDeleted", new Object[0])).j();
        toaVar.E(false);
    }
}
