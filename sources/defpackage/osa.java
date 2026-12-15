package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class osa extends ttc {
    public final qsa h;

    public osa(qsa qsaVar, egb egbVar, long j, int i) {
        super(i, j, egbVar);
        this.h = qsaVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        wpa wpaVar;
        db7 messageObject;
        qsa qsaVar = this.h;
        tsa tsaVar = qsaVar.G;
        int i = 0;
        while (true) {
            nra[] nraVarArr = tsaVar.n0;
            if (i < nraVarArr.length) {
                wpa wpaVar2 = nraVarArr[i].h;
                if (wpaVar2 != null && wpaVar2.getAdapter() == qsaVar) {
                    wpaVar = tsaVar.n0[i].h;
                    break;
                }
                i++;
            } else {
                wpaVar = null;
                break;
            }
        }
        if (wpaVar != null) {
            for (int i2 = 0; i2 < wpaVar.getChildCount(); i2++) {
                View childAt = wpaVar.getChildAt(i2);
                if ((childAt instanceof wsa) && (messageObject = ((wsa) childAt).getMessageObject()) != null && messageObject.y4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        xfb xfbVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        xfbVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                db7 db7Var = (db7) xfbVar.j.get(num);
                if (db7Var != null && (storyItem = db7Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                xfbVar.x();
            }
        }
        return true;
    }
}
