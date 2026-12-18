package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class hxa implements wd, qr7 {
    public final m0b a;
    public final TL_stories.StoryItem b;

    public hxa(m0b m0bVar, TL_stories.StoryItem storyItem) {
        this.a = m0bVar;
        this.b = storyItem;
    }

    @Override
    public final void a(String str) {
        this.a.D0(this.b, str);
    }

    @Override
    public final void p(ee eeVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        m0b m0bVar = this.a;
        e eVar = m0bVar.i1;
        eVar.getMessagesController().O1().r(arrayList, m0bVar.a1);
        d51.b0(eVar).Q(2131624067, 36, on6.G(1, "StoriesDeleted", new Object[0])).j();
        m0bVar.E(false);
    }
}
