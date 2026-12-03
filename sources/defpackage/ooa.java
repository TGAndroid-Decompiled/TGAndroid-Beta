package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class ooa extends ipc {
    public final qoa h;

    public ooa(qoa qoaVar, wbb wbbVar, long j, int i) {
        super(i, j, wbbVar);
        this.h = qoaVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        xla xlaVar;
        s87 messageObject;
        qoa qoaVar = this.h;
        toa toaVar = qoaVar.G;
        int i = 0;
        while (true) {
            nna[] nnaVarArr = toaVar.n0;
            if (i < nnaVarArr.length) {
                xla xlaVar2 = nnaVarArr[i].h;
                if (xlaVar2 != null && xlaVar2.getAdapter() == qoaVar) {
                    xlaVar = toaVar.n0[i].h;
                    break;
                }
                i++;
            } else {
                xlaVar = null;
                break;
            }
        }
        if (xlaVar != null) {
            for (int i2 = 0; i2 < xlaVar.getChildCount(); i2++) {
                View childAt = xlaVar.getChildAt(i2);
                if ((childAt instanceof xoa) && (messageObject = ((xoa) childAt).getMessageObject()) != null && messageObject.w4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        pbb pbbVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        pbbVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                s87 s87Var = (s87) pbbVar.j.get(num);
                if (s87Var != null && (storyItem = s87Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                pbbVar.x();
            }
        }
        return true;
    }
}
