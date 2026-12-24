package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class v1b extends l6d {
    public final x1b h;

    public v1b(x1b x1bVar, upb upbVar, long j, int i) {
        super(i, j, upbVar);
        this.h = x1bVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        kza kzaVar;
        fi7 messageObject;
        x1b x1bVar = this.h;
        a2b a2bVar = x1bVar.J;
        int i = 0;
        while (true) {
            w0b[] w0bVarArr = a2bVar.b0;
            if (i < w0bVarArr.length) {
                kza kzaVar2 = w0bVarArr[i].h;
                if (kzaVar2 != null && kzaVar2.getAdapter() == x1bVar) {
                    kzaVar = a2bVar.b0[i].h;
                    break;
                }
                i++;
            } else {
                kzaVar = null;
                break;
            }
        }
        if (kzaVar != null) {
            for (int i2 = 0; i2 < kzaVar.getChildCount(); i2++) {
                View childAt = kzaVar.getChildAt(i2);
                if ((childAt instanceof d2b) && (messageObject = ((d2b) childAt).getMessageObject()) != null && messageObject.I4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        mpb mpbVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        mpbVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                fi7 fi7Var = (fi7) mpbVar.j.get(num);
                if (fi7Var != null && (storyItem = fi7Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                mpbVar.x();
            }
        }
        return true;
    }
}
