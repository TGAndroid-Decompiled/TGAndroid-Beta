package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class ipa implements vd, am7 {
    public final tsa a;
    public final TL_stories.StoryItem b;

    public ipa(tsa tsaVar, TL_stories.StoryItem storyItem) {
        this.a = tsaVar;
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
        tsa tsaVar = this.a;
        e eVar = tsaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, tsaVar.m1);
        m41.b0(eVar).Q(2131624053, 36, ki6.G(1, "StoriesDeleted", new Object[0])).j();
        tsaVar.F(false);
    }
}
