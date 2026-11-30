package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class nla extends ylc {
    public final pla h;

    public nla(pla plaVar, s8b s8bVar, long j, int i) {
        super(i, j, s8bVar);
        this.h = plaVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        xia xiaVar;
        y57 messageObject;
        pla plaVar = this.h;
        sla slaVar = plaVar.G;
        int i = 0;
        while (true) {
            nka[] nkaVarArr = slaVar.n0;
            if (i < nkaVarArr.length) {
                xia xiaVar2 = nkaVarArr[i].h;
                if (xiaVar2 != null && xiaVar2.getAdapter() == plaVar) {
                    xiaVar = slaVar.n0[i].h;
                    break;
                }
                i++;
            } else {
                xiaVar = null;
                break;
            }
        }
        if (xiaVar != null) {
            for (int i2 = 0; i2 < xiaVar.getChildCount(); i2++) {
                View childAt = xiaVar.getChildAt(i2);
                if ((childAt instanceof vla) && (messageObject = ((vla) childAt).getMessageObject()) != null && messageObject.w4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        l8b l8bVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        l8bVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                y57 y57Var = (y57) l8bVar.j.get(num);
                if (y57Var != null && (storyItem = y57Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                l8bVar.x();
            }
        }
        return true;
    }
}
