package defpackage;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class pna implements ou4, vl7, tm3 {
    public final uqa a;

    public pna(uqa uqaVar) {
        this.a = uqaVar;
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
        uqa uqaVar = this.a;
        if (!z) {
            uqaVar.requestLayout();
        }
        uqaVar.setVisibleHeight(uqaVar.D1);
    }

    @Override
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        UndoView undoView;
        uqa uqaVar = this.a;
        SparseArray[] sparseArrayArr = uqaVar.S0;
        e eVar = uqaVar.k1;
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
                    arrayList2.add((xa7) sparseArrayArr[i3].get(num.intValue()));
                }
            }
            sparseArrayArr[i3].clear();
            i3--;
        }
        uqaVar.T0 = 0;
        uqaVar.s1(false);
        gqa gqaVar = uqaVar.K;
        if (gqaVar != null) {
            gqaVar.x.clear();
        }
        UndoView undoView2 = null;
        if (arrayList.size() <= 1 && ((wl7) arrayList.get(0)).a != eVar.getUserConfig().e() && charSequence == null) {
            long j = ((wl7) arrayList.get(0)).a;
            Bundle m = du2.m("scrollToTopOnResume", true);
            if (fj3.B(j)) {
                m.putInt("enc_id", (int) (j & 4294967295L));
            } else {
                if (fj3.D(j)) {
                    m.putLong("user_id", j);
                } else {
                    m.putLong("chat_id", -j);
                }
                if (!eVar.getMessagesController().C(m, zm3Var, null, null)) {
                    return true;
                }
            }
            eVar.getNotificationCenter().k(yv7.s, new Object[0]);
            yv1 yv1Var = new yv1(m);
            kt4.a(yv1Var, (wl7) arrayList.get(0));
            zm3Var.presentFragment(yv1Var, true);
            yv1Var.rc(arrayList2);
            return true;
        }
        uqaVar.P1(true);
        int i6 = 0;
        while (i6 < arrayList.size()) {
            long j2 = ((wl7) arrayList.get(i6)).a;
            if (charSequence != null) {
                eVar.getSendMessagesHelper().q0(tfa.c(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            eVar.getSendMessagesHelper().p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
            i6++;
            z3 = z3;
            undoView2 = undoView2;
        }
        boolean z4 = z3;
        UndoView undoView3 = undoView2;
        zm3Var.finishFragment();
        if (eVar instanceof ProfileActivity) {
            undoView = ((ProfileActivity) eVar).P;
        } else {
            undoView = undoView3;
        }
        if (undoView != null) {
            if (arrayList.size() == z4) {
                undoView.m(((wl7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                return z4;
            }
            undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
            return z4;
        }
        return z4;
    }

    @Override
    public final boolean w(zm3 zm3Var) {
        return false;
    }
}
