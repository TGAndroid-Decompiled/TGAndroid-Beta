package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class fra extends yrc {
    public final hra h;

    public fra(hra hraVar, reb rebVar, long j, int i) {
        super(i, j, rebVar);
        this.h = hraVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        ooa ooaVar;
        pa7 messageObject;
        hra hraVar = this.h;
        kra kraVar = hraVar.G;
        int i = 0;
        while (true) {
            eqa[] eqaVarArr = kraVar.n0;
            if (i < eqaVarArr.length) {
                ooa ooaVar2 = eqaVarArr[i].h;
                if (ooaVar2 != null && ooaVar2.getAdapter() == hraVar) {
                    ooaVar = kraVar.n0[i].h;
                    break;
                }
                i++;
            } else {
                ooaVar = null;
                break;
            }
        }
        if (ooaVar != null) {
            for (int i2 = 0; i2 < ooaVar.getChildCount(); i2++) {
                View childAt = ooaVar.getChildAt(i2);
                if ((childAt instanceof ora) && (messageObject = ((ora) childAt).getMessageObject()) != null && messageObject.x4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        keb kebVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        kebVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                pa7 pa7Var = (pa7) kebVar.j.get(num);
                if (pa7Var != null && (storyItem = pa7Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                kebVar.x();
            }
        }
        return true;
    }
}
