package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class fpa implements vd, xl7 {
    public final qsa a;
    public final TL_stories.StoryItem b;

    public fpa(qsa qsaVar, TL_stories.StoryItem storyItem) {
        this.a = qsaVar;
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
        qsa qsaVar = this.a;
        e eVar = qsaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, qsaVar.m1);
        m41.b0(eVar).Q(2131624053, 36, hi6.G(1, "StoriesDeleted", new Object[0])).j();
        qsaVar.F(false);
    }
}
