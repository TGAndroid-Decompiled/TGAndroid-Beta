package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class h0b extends b4d {
    public final j0b h;

    public h0b(j0b j0bVar, vnb vnbVar, long j, int i) {
        super(i, j, vnbVar);
        this.h = j0bVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        txa txaVar;
        ug7 messageObject;
        j0b j0bVar = this.h;
        m0b m0bVar = j0bVar.J;
        int i = 0;
        while (true) {
            hza[] hzaVarArr = m0bVar.b0;
            if (i < hzaVarArr.length) {
                txa txaVar2 = hzaVarArr[i].h;
                if (txaVar2 != null && txaVar2.getAdapter() == j0bVar) {
                    txaVar = m0bVar.b0[i].h;
                    break;
                }
                i++;
            } else {
                txaVar = null;
                break;
            }
        }
        if (txaVar != null) {
            for (int i2 = 0; i2 < txaVar.getChildCount(); i2++) {
                View childAt = txaVar.getChildAt(i2);
                if ((childAt instanceof p0b) && (messageObject = ((p0b) childAt).getMessageObject()) != null && messageObject.B4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        onb onbVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        onbVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                ug7 ug7Var = (ug7) onbVar.j.get(num);
                if (ug7Var != null && (storyItem = ug7Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                onbVar.x();
            }
        }
        return true;
    }
}
