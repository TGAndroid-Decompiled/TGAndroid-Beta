package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class poa extends jpc {
    public final roa h;

    public poa(roa roaVar, xbb xbbVar, long j, int i) {
        super(i, j, xbbVar);
        this.h = roaVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        yla ylaVar;
        t87 messageObject;
        roa roaVar = this.h;
        uoa uoaVar = roaVar.G;
        int i = 0;
        while (true) {
            ona[] onaVarArr = uoaVar.n0;
            if (i < onaVarArr.length) {
                yla ylaVar2 = onaVarArr[i].h;
                if (ylaVar2 != null && ylaVar2.getAdapter() == roaVar) {
                    ylaVar = uoaVar.n0[i].h;
                    break;
                }
                i++;
            } else {
                ylaVar = null;
                break;
            }
        }
        if (ylaVar != null) {
            for (int i2 = 0; i2 < ylaVar.getChildCount(); i2++) {
                View childAt = ylaVar.getChildAt(i2);
                if ((childAt instanceof yoa) && (messageObject = ((yoa) childAt).getMessageObject()) != null && messageObject.w4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        qbb qbbVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        qbbVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                t87 t87Var = (t87) qbbVar.j.get(num);
                if (t87Var != null && (storyItem = t87Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                qbbVar.x();
            }
        }
        return true;
    }
}
