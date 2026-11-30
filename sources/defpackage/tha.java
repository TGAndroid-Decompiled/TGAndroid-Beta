package defpackage;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class tha implements uq4, pg7, xj3 {
    public final sla a;

    public tha(sla slaVar) {
        this.a = slaVar;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void a(String str) {
        this.a.w0(str);
    }

    public final void b(boolean z) {
        sla slaVar = this.a;
        if (!z) {
            slaVar.requestLayout();
        }
        slaVar.setVisibleHeight(slaVar.Q1);
    }

    @Override
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
        UndoView undoView;
        sla slaVar = this.a;
        SparseArray[] sparseArrayArr = slaVar.c1;
        e eVar = slaVar.y1;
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
                    arrayList2.add((y57) sparseArrayArr[i3].get(num.intValue()));
                }
            }
            sparseArrayArr[i3].clear();
            i3--;
        }
        slaVar.d1 = 0;
        slaVar.l1(false);
        dla dlaVar = slaVar.U;
        if (dlaVar != null) {
            dlaVar.x.clear();
        }
        UndoView undoView2 = null;
        if (arrayList.size() <= 1 && ((qg7) arrayList.get(0)).a != eVar.getUserConfig().e() && charSequence == null) {
            long j = ((qg7) arrayList.get(0)).a;
            Bundle l = ks2.l("scrollToTopOnResume", true);
            if (fg3.B(j)) {
                l.putInt("enc_id", (int) (j & 4294967295L));
            } else {
                if (fg3.D(j)) {
                    l.putLong("user_id", j);
                } else {
                    l.putLong("chat_id", -j);
                }
                if (!eVar.getMessagesController().C(l, dk3Var, null, null)) {
                    return true;
                }
            }
            eVar.getNotificationCenter().k(ep7.s, new Object[0]);
            cv1 cv1Var = new cv1(l);
            pp4.a(cv1Var, (qg7) arrayList.get(0));
            dk3Var.presentFragment(cv1Var, true);
            cv1Var.bc(arrayList2);
            return true;
        }
        slaVar.J1(true);
        int i6 = 0;
        while (i6 < arrayList.size()) {
            long j2 = ((qg7) arrayList.get(i6)).a;
            if (charSequence != null) {
                eVar.getSendMessagesHelper().q0(caa.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            eVar.getSendMessagesHelper().p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
            i6++;
            z3 = z3;
            undoView2 = undoView2;
        }
        boolean z4 = z3;
        UndoView undoView3 = undoView2;
        dk3Var.finishFragment();
        if (eVar instanceof ProfileActivity) {
            undoView = ((ProfileActivity) eVar).M;
        } else {
            undoView = undoView3;
        }
        if (undoView != null) {
            if (arrayList.size() == z4) {
                undoView.m(((qg7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                return z4;
            }
            undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
            return z4;
        }
        return z4;
    }

    @Override
    public final boolean s(dk3 dk3Var) {
        return false;
    }
}
