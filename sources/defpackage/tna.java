package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class tna implements ud, xk7 {
    public final era a;
    public final TL_stories.StoryItem b;

    public tna(era eraVar, TL_stories.StoryItem storyItem) {
        this.a = eraVar;
        this.b = storyItem;
    }

    @Override
    public final void a(String str) {
        this.a.C0(this.b, str);
    }

    @Override
    public final void p(ce ceVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        era eraVar = this.a;
        e eVar = eraVar.y1;
        eVar.getMessagesController().O1().r(arrayList, eraVar.m1);
        m41.b0(eVar).Q(2131624053, 36, jh6.G(1, "StoriesDeleted", new Object[0])).j();
        eraVar.F(false);
    }
}
