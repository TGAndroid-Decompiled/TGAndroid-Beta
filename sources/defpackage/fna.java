package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class fna implements td, ek7 {
    public final oqa a;
    public final TL_stories.StoryItem b;

    public fna(oqa oqaVar, TL_stories.StoryItem storyItem) {
        this.a = oqaVar;
        this.b = storyItem;
    }

    @Override
    public final void a(String str) {
        this.a.C0(this.b, str);
    }

    @Override
    public final void r(wd wdVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        oqa oqaVar = this.a;
        e eVar = oqaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, oqaVar.m1);
        h41.b0(eVar).Q(2131624053, 36, fg6.G(1, "StoriesDeleted", new Object[0])).j();
        oqaVar.F(false);
    }
}
