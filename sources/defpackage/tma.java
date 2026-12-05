package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class tma implements nd, yj7 {
    public final bqa a;
    public final TL_stories.StoryItem b;

    public tma(bqa bqaVar, TL_stories.StoryItem storyItem) {
        this.a = bqaVar;
        this.b = storyItem;
    }

    @Override
    public final void a(String str) {
        this.a.C0(this.b, str);
    }

    @Override
    public final void n(qd qdVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        bqa bqaVar = this.a;
        e eVar = bqaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, bqaVar.m1);
        c41.b0(eVar).Q(2131624052, 36, ag6.G(1, "StoriesDeleted", new Object[0])).j();
        bqaVar.F(false);
    }
}
