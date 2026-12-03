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
        zla zlaVar;
        u87 messageObject;
        roa roaVar = this.h;
        uoa uoaVar = roaVar.G;
        int i = 0;
        while (true) {
            pna[] pnaVarArr = uoaVar.n0;
            if (i < pnaVarArr.length) {
                zla zlaVar2 = pnaVarArr[i].h;
                if (zlaVar2 != null && zlaVar2.getAdapter() == roaVar) {
                    zlaVar = uoaVar.n0[i].h;
                    break;
                }
                i++;
            } else {
                zlaVar = null;
                break;
            }
        }
        if (zlaVar != null) {
            for (int i2 = 0; i2 < zlaVar.getChildCount(); i2++) {
                View childAt = zlaVar.getChildAt(i2);
                if ((childAt instanceof yoa) && (messageObject = ((yoa) childAt).getMessageObject()) != null && messageObject.x4()) {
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
                u87 u87Var = (u87) qbbVar.j.get(num);
                if (u87Var != null && (storyItem = u87Var.l) != null) {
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
