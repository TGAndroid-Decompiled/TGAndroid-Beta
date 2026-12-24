package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class hra implements vd, cn7 {
    public final kua a;
    public final TL_stories.StoryItem b;

    public hra(kua kuaVar, TL_stories.StoryItem storyItem) {
        this.a = kuaVar;
        this.b = storyItem;
    }

    @Override
    public final void a(String str) {
        this.a.E0(this.b, str);
    }

    @Override
    public final void u(de deVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        kua kuaVar = this.a;
        e eVar = kuaVar.h1;
        eVar.getMessagesController().Q1().r(arrayList, kuaVar.Z0);
        j41.b0(eVar).Q(2131624054, 36, wi6.G(1, "StoriesDeleted", new Object[0])).j();
        kuaVar.E(false);
    }
}
