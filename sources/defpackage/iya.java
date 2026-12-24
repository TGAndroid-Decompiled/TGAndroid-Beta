package defpackage;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class iya implements uy4, ct7, aq3 {
    public final a2b a;

    public iya(a2b a2bVar) {
        this.a = a2bVar;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void a(String str) {
        this.a.C0(str);
    }

    public final void b(boolean z) {
        a2b a2bVar = this.a;
        if (!z) {
            a2bVar.requestLayout();
        }
        a2bVar.setVisibleHeight(a2bVar.D1);
    }

    @Override
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
        UndoView undoView;
        a2b a2bVar = this.a;
        SparseArray[] sparseArrayArr = a2bVar.S0;
        e eVar = a2bVar.k1;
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
                    arrayList2.add((fi7) sparseArrayArr[i3].get(num.intValue()));
                }
            }
            sparseArrayArr[i3].clear();
            i3--;
        }
        a2bVar.T0 = 0;
        a2bVar.r1(false);
        l1b l1bVar = a2bVar.K;
        if (l1bVar != null) {
            l1bVar.x.clear();
        }
        UndoView undoView2 = null;
        if (arrayList.size() <= 1 && ((dt7) arrayList.get(0)).a != eVar.getUserConfig().e() && charSequence == null) {
            long j = ((dt7) arrayList.get(0)).a;
            Bundle m = ax2.m("scrollToTopOnResume", true);
            if (km3.B(j)) {
                m.putInt("enc_id", (int) (j & 4294967295L));
            } else {
                if (km3.D(j)) {
                    m.putLong("user_id", j);
                } else {
                    m.putLong("chat_id", -j);
                }
                if (!eVar.getMessagesController().C(m, gq3Var, null, null)) {
                    return true;
                }
            }
            eVar.getNotificationCenter().k(j38.s, new Object[0]);
            yx1 yx1Var = new yx1(m);
            px4.a(yx1Var, (dt7) arrayList.get(0));
            gq3Var.presentFragment(yx1Var, true);
            yx1Var.nc(arrayList2);
            return true;
        }
        a2bVar.O1(true);
        int i6 = 0;
        while (i6 < arrayList.size()) {
            long j2 = ((dt7) arrayList.get(i6)).a;
            if (charSequence != null) {
                eVar.getSendMessagesHelper().q0(cqa.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            eVar.getSendMessagesHelper().p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
            i6++;
            z3 = z3;
            undoView2 = undoView2;
        }
        boolean z4 = z3;
        UndoView undoView3 = undoView2;
        gq3Var.finishFragment();
        if (eVar instanceof ProfileActivity) {
            undoView = ((ProfileActivity) eVar).P;
        } else {
            undoView = undoView3;
        }
        if (undoView != null) {
            if (arrayList.size() == z4) {
                undoView.m(((dt7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                return z4;
            }
            undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
            return z4;
        }
        return z4;
    }

    @Override
    public final boolean v(gq3 gq3Var) {
        return false;
    }
}
