package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class qqa extends fgf {
    public final sqa h;

    public qqa(sqa sqaVar, deb debVar, long j, int i) {
        super(i, j, debVar);
        this.h = sqaVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        roa roaVar;
        xa7 messageObject;
        sqa sqaVar = this.h;
        uqa uqaVar = sqaVar.J;
        int i = 0;
        while (true) {
            spa[] spaVarArr = uqaVar.b0;
            if (i < spaVarArr.length) {
                roa roaVar2 = spaVarArr[i].h;
                if (roaVar2 != null && roaVar2.getAdapter() == sqaVar) {
                    roaVar = uqaVar.b0[i].h;
                    break;
                }
                i++;
            } else {
                roaVar = null;
                break;
            }
        }
        if (roaVar != null) {
            for (int i2 = 0; i2 < roaVar.getChildCount(); i2++) {
                View childAt = roaVar.getChildAt(i2);
                if ((childAt instanceof xqa) && (messageObject = ((xqa) childAt).getMessageObject()) != null && messageObject.J4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override
    public final boolean d(ArrayList arrayList, whd whdVar) {
        TL_stories.StoryItem storyItem;
        wdb wdbVar = this.h.s;
        ArrayList<dsc> arrayList2 = whdVar.views;
        wdbVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                dsc dscVar = arrayList2.get(i);
                xa7 xa7Var = (xa7) wdbVar.j.get(num);
                if (xa7Var != null && (storyItem = xa7Var.l) != null) {
                    storyItem.views = dscVar;
                    z = true;
                }
            }
            if (z) {
                wdbVar.x();
            }
        }
        return true;
    }
}
