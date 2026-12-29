package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class jsa extends ckf {
    public final lsa h;

    public jsa(lsa lsaVar, xfb xfbVar, long j, int i) {
        super(i, j, xfbVar);
        this.h = lsaVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        kqa kqaVar;
        dc7 messageObject;
        lsa lsaVar = this.h;
        nsa nsaVar = lsaVar.J;
        int i = 0;
        while (true) {
            lra[] lraVarArr = nsaVar.b0;
            if (i < lraVarArr.length) {
                kqa kqaVar2 = lraVarArr[i].h;
                if (kqaVar2 != null && kqaVar2.getAdapter() == lsaVar) {
                    kqaVar = nsaVar.b0[i].h;
                    break;
                }
                i++;
            } else {
                kqaVar = null;
                break;
            }
        }
        if (kqaVar != null) {
            for (int i2 = 0; i2 < kqaVar.getChildCount(); i2++) {
                View childAt = kqaVar.getChildAt(i2);
                if ((childAt instanceof qsa) && (messageObject = ((qsa) childAt).getMessageObject()) != null && messageObject.K4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override
    public final boolean d(ArrayList arrayList, qkd qkdVar) {
        TL_stories.StoryItem storyItem;
        pfb pfbVar = this.h.s;
        ArrayList<vuc> arrayList2 = qkdVar.views;
        pfbVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                vuc vucVar = arrayList2.get(i);
                dc7 dc7Var = (dc7) pfbVar.j.get(num);
                if (dc7Var != null && (storyItem = dc7Var.l) != null) {
                    storyItem.views = vucVar;
                    z = true;
                }
            }
            if (z) {
                pfbVar.x();
            }
        }
        return true;
    }
}
