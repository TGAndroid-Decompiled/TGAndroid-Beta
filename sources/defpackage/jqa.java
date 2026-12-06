package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class jqa extends frc {
    public final lqa h;

    public jqa(lqa lqaVar, vdb vdbVar, long j, int i) {
        super(i, j, vdbVar);
        this.h = lqaVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        tna tnaVar;
        k97 messageObject;
        lqa lqaVar = this.h;
        oqa oqaVar = lqaVar.G;
        int i = 0;
        while (true) {
            jpa[] jpaVarArr = oqaVar.n0;
            if (i < jpaVarArr.length) {
                tna tnaVar2 = jpaVarArr[i].h;
                if (tnaVar2 != null && tnaVar2.getAdapter() == lqaVar) {
                    tnaVar = oqaVar.n0[i].h;
                    break;
                }
                i++;
            } else {
                tnaVar = null;
                break;
            }
        }
        if (tnaVar != null) {
            for (int i2 = 0; i2 < tnaVar.getChildCount(); i2++) {
                View childAt = tnaVar.getChildAt(i2);
                if ((childAt instanceof sqa) && (messageObject = ((sqa) childAt).getMessageObject()) != null && messageObject.x4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        odb odbVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        odbVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                k97 k97Var = (k97) odbVar.j.get(num);
                if (k97Var != null && (storyItem = k97Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                odbVar.x();
            }
        }
        return true;
    }
}
