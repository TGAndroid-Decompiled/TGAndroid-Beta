package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class gpa implements vd, yl7 {
    public final rsa a;
    public final TL_stories.StoryItem b;

    public gpa(rsa rsaVar, TL_stories.StoryItem storyItem) {
        this.a = rsaVar;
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
        rsa rsaVar = this.a;
        e eVar = rsaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, rsaVar.m1);
        m41.b0(eVar).Q(2131624053, 36, ii6.G(1, "StoriesDeleted", new Object[0])).j();
        rsaVar.F(false);
    }
}
