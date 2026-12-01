package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class aoa extends ooc {
    public final coa h;

    public aoa(coa coaVar, ebb ebbVar, long j, int i) {
        super(i, j, ebbVar);
        this.h = coaVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        jla jlaVar;
        z77 messageObject;
        coa coaVar = this.h;
        foa foaVar = coaVar.G;
        int i = 0;
        while (true) {
            zma[] zmaVarArr = foaVar.n0;
            if (i < zmaVarArr.length) {
                jla jlaVar2 = zmaVarArr[i].h;
                if (jlaVar2 != null && jlaVar2.getAdapter() == coaVar) {
                    jlaVar = foaVar.n0[i].h;
                    break;
                }
                i++;
            } else {
                jlaVar = null;
                break;
            }
        }
        if (jlaVar != null) {
            for (int i2 = 0; i2 < jlaVar.getChildCount(); i2++) {
                View childAt = jlaVar.getChildAt(i2);
                if ((childAt instanceof joa) && (messageObject = ((joa) childAt).getMessageObject()) != null && messageObject.w4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        xab xabVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        xabVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                z77 z77Var = (z77) xabVar.j.get(num);
                if (z77Var != null && (storyItem = z77Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                xabVar.x();
            }
        }
        return true;
    }
}
