package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class tma extends gnc {
    public final vma h;

    public tma(vma vmaVar, z9b z9bVar, long j, int i) {
        super(i, j, z9bVar);
        this.h = vmaVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        dka dkaVar;
        a77 messageObject;
        vma vmaVar = this.h;
        yma ymaVar = vmaVar.G;
        int i = 0;
        while (true) {
            tla[] tlaVarArr = ymaVar.n0;
            if (i < tlaVarArr.length) {
                dka dkaVar2 = tlaVarArr[i].h;
                if (dkaVar2 != null && dkaVar2.getAdapter() == vmaVar) {
                    dkaVar = ymaVar.n0[i].h;
                    break;
                }
                i++;
            } else {
                dkaVar = null;
                break;
            }
        }
        if (dkaVar != null) {
            for (int i2 = 0; i2 < dkaVar.getChildCount(); i2++) {
                View childAt = dkaVar.getChildAt(i2);
                if ((childAt instanceof cna) && (messageObject = ((cna) childAt).getMessageObject()) != null && messageObject.w4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        s9b s9bVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        s9bVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                a77 a77Var = (a77) s9bVar.j.get(num);
                if (a77Var != null && (storyItem = a77Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                s9bVar.x();
            }
        }
        return true;
    }
}
