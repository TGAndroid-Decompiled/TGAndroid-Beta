package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class cpa implements vd, ul7 {
    public final nsa a;
    public final TL_stories.StoryItem b;

    public cpa(nsa nsaVar, TL_stories.StoryItem storyItem) {
        this.a = nsaVar;
        this.b = storyItem;
    }

    @Override
    public final void a(String str) {
        this.a.C0(this.b, str);
    }

    @Override
    public final void o(de deVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        nsa nsaVar = this.a;
        e eVar = nsaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, nsaVar.m1);
        m41.b0(eVar).Q(2131624053, 36, fi6.G(1, "StoriesDeleted", new Object[0])).j();
        nsaVar.F(false);
    }
}
