package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class pya implements ve, ys7 {
    public final s1b a;
    public final TL_stories.StoryItem b;

    public pya(s1b s1bVar, TL_stories.StoryItem storyItem) {
        this.a = s1bVar;
        this.b = storyItem;
    }

    @Override
    public final void a(String str) {
        this.a.E0(this.b, str);
    }

    @Override
    public final void o(df dfVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        s1b s1bVar = this.a;
        e eVar = s1bVar.k1;
        eVar.getMessagesController().S1().r(arrayList, s1bVar.c1);
        x51.b0(eVar).Q(2131624068, 36, qo6.G(1, "StoriesDeleted", new Object[0])).j();
        s1bVar.E(false);
    }
}
