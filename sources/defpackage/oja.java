package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class oja implements sh7, fd {
    public final yma a;
    public final TL_stories.StoryItem b;

    public oja(yma ymaVar, TL_stories.StoryItem storyItem) {
        this.a = ymaVar;
        this.b = storyItem;
    }

    @Override
    public final void a(String str) {
        this.a.y0(this.b, str);
    }

    @Override
    public final void u(id idVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        yma ymaVar = this.a;
        e eVar = ymaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, ymaVar.m1);
        e31.b0(eVar).Q(2131624052, 36, xd6.G(1, "StoriesDeleted", new Object[0])).j();
        ymaVar.E(false);
    }
}
