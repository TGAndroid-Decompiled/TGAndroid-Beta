package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class lsa extends ptc {
    public final nsa h;

    public lsa(nsa nsaVar, bgb bgbVar, long j, int i) {
        super(i, j, bgbVar);
        this.h = nsaVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        tpa tpaVar;
        ab7 messageObject;
        nsa nsaVar = this.h;
        qsa qsaVar = nsaVar.G;
        int i = 0;
        while (true) {
            kra[] kraVarArr = qsaVar.n0;
            if (i < kraVarArr.length) {
                tpa tpaVar2 = kraVarArr[i].h;
                if (tpaVar2 != null && tpaVar2.getAdapter() == nsaVar) {
                    tpaVar = qsaVar.n0[i].h;
                    break;
                }
                i++;
            } else {
                tpaVar = null;
                break;
            }
        }
        if (tpaVar != null) {
            for (int i2 = 0; i2 < tpaVar.getChildCount(); i2++) {
                View childAt = tpaVar.getChildAt(i2);
                if ((childAt instanceof tsa) && (messageObject = ((tsa) childAt).getMessageObject()) != null && messageObject.y4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        ufb ufbVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        ufbVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                ab7 ab7Var = (ab7) ufbVar.j.get(num);
                if (ab7Var != null && (storyItem = ab7Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                ufbVar.x();
            }
        }
        return true;
    }
}
