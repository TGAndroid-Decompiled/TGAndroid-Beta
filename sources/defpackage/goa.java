package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class goa implements re, vl7 {
    public final uqa a;
    public final TL_stories.StoryItem b;

    public goa(uqa uqaVar, TL_stories.StoryItem storyItem) {
        this.a = uqaVar;
        this.b = storyItem;
    }

    @Override
    public final void a(String str) {
        this.a.F0(this.b, str);
    }

    @Override
    public final void u(ze zeVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        uqa uqaVar = this.a;
        e eVar = uqaVar.k1;
        eVar.getMessagesController().S1().r(arrayList, uqaVar.c1);
        u41.b0(eVar).Q(2131624068, 36, ki6.G(1, "StoriesDeleted", new Object[0])).j();
        uqaVar.E(false);
    }
}
