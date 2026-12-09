package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class aoa implements vd, kl7 {
    public final kra a;
    public final TL_stories.StoryItem b;

    public aoa(kra kraVar, TL_stories.StoryItem storyItem) {
        this.a = kraVar;
        this.b = storyItem;
    }

    @Override
    public final void a(String str) {
        this.a.C0(this.b, str);
    }

    @Override
    public final void m(de deVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        kra kraVar = this.a;
        e eVar = kraVar.y1;
        eVar.getMessagesController().O1().r(arrayList, kraVar.m1);
        m41.b0(eVar).Q(2131624053, 36, kh6.G(1, "StoriesDeleted", new Object[0])).j();
        kraVar.F(false);
    }
}
