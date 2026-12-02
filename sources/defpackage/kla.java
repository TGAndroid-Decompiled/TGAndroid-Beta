package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class kla implements nj7, md {
    public final uoa a;
    public final TL_stories.StoryItem b;

    public kla(uoa uoaVar, TL_stories.StoryItem storyItem) {
        this.a = uoaVar;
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
        uoa uoaVar = this.a;
        e eVar = uoaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, uoaVar.m1);
        b41.b0(eVar).Q(2131624052, 36, pf6.G(1, "StoriesDeleted", new Object[0])).j();
        uoaVar.E(false);
    }
}
