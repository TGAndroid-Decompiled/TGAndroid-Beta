package defpackage;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class kpa implements pu4, an7, um3 {
    public final nsa a;

    public kpa(nsa nsaVar) {
        this.a = nsaVar;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void a(String str) {
        this.a.D0(str);
    }

    public final void b(boolean z) {
        nsa nsaVar = this.a;
        if (!z) {
            nsaVar.requestLayout();
        }
        nsaVar.setVisibleHeight(nsaVar.D1);
    }

    @Override
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        UndoView undoView;
        nsa nsaVar = this.a;
        SparseArray[] sparseArrayArr = nsaVar.S0;
        e eVar = nsaVar.k1;
        ArrayList arrayList2 = new ArrayList();
        boolean z3 = true;
        int i3 = 1;
        while (true) {
            int i4 = 0;
            if (i3 < 0) {
                break;
            }
            ArrayList arrayList3 = new ArrayList();
            for (int i5 = 0; i5 < sparseArrayArr[i3].size(); i5++) {
                arrayList3.add(Integer.valueOf(sparseArrayArr[i3].keyAt(i5)));
            }
            Collections.sort(arrayList3);
            int size = arrayList3.size();
            while (i4 < size) {
                Object obj = arrayList3.get(i4);
                i4++;
                Integer num = (Integer) obj;
                if (num.intValue() > 0) {
                    arrayList2.add((dc7) sparseArrayArr[i3].get(num.intValue()));
                }
            }
            sparseArrayArr[i3].clear();
            i3--;
        }
        nsaVar.T0 = 0;
        nsaVar.s1(false);
        zra zraVar = nsaVar.K;
        if (zraVar != null) {
            zraVar.x.clear();
        }
        UndoView undoView2 = null;
        if (arrayList.size() <= 1 && ((bn7) arrayList.get(0)).a != eVar.getUserConfig().e() && charSequence == null) {
            long j = ((bn7) arrayList.get(0)).a;
            Bundle m = eu2.m("scrollToTopOnResume", true);
            if (gj3.B(j)) {
                m.putInt("enc_id", (int) (j & 4294967295L));
            } else {
                if (gj3.D(j)) {
                    m.putLong("user_id", j);
                } else {
                    m.putLong("chat_id", -j);
                }
                if (!eVar.getMessagesController().C(m, an3Var, null, null)) {
                    return true;
                }
            }
            eVar.getNotificationCenter().k(ex7.s, new Object[0]);
            yv1 yv1Var = new yv1(m);
            lt4.a(yv1Var, (bn7) arrayList.get(0));
            an3Var.presentFragment(yv1Var, true);
            yv1Var.tc(arrayList2);
            return true;
        }
        nsaVar.P1(true);
        int i6 = 0;
        while (i6 < arrayList.size()) {
            long j2 = ((bn7) arrayList.get(i6)).a;
            if (charSequence != null) {
                eVar.getSendMessagesHelper().q0(mha.c(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            eVar.getSendMessagesHelper().p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
            i6++;
            z3 = z3;
            undoView2 = undoView2;
        }
        boolean z4 = z3;
        UndoView undoView3 = undoView2;
        an3Var.finishFragment();
        if (eVar instanceof ProfileActivity) {
            undoView = ((ProfileActivity) eVar).P;
        } else {
            undoView = undoView3;
        }
        if (undoView != null) {
            if (arrayList.size() == z4) {
                undoView.m(((bn7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                return z4;
            }
            undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
            return z4;
        }
        return z4;
    }

    @Override
    public final boolean w(an3 an3Var) {
        return false;
    }
}
