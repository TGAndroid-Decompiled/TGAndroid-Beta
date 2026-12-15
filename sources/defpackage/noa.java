package defpackage;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class noa implements rt4, ul7, hm3 {
    public final nsa a;

    public noa(nsa nsaVar) {
        this.a = nsaVar;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void a(String str) {
        this.a.A0(str);
    }

    public final void b(boolean z) {
        nsa nsaVar = this.a;
        if (!z) {
            nsaVar.requestLayout();
        }
        nsaVar.setVisibleHeight(nsaVar.S1);
    }

    @Override
    public final boolean r(nm3 nm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, s9c s9cVar) {
        UndoView undoView;
        nsa nsaVar = this.a;
        SparseArray[] sparseArrayArr = nsaVar.c1;
        e eVar = nsaVar.y1;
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
        nsaVar.d1 = 0;
        nsaVar.p1(false);
        yra yraVar = nsaVar.U;
        if (yraVar != null) {
            yraVar.x.clear();
        }
        UndoView undoView2 = null;
        if (arrayList.size() <= 1 && ((vl7) arrayList.get(0)).a != eVar.getUserConfig().e() && charSequence == null) {
            long j = ((vl7) arrayList.get(0)).a;
            Bundle j2 = zu2.j("scrollToTopOnResume", true);
            if (ri3.B(j)) {
                j2.putInt("enc_id", (int) (j & 4294967295L));
            } else {
                if (ri3.D(j)) {
                    j2.putLong("user_id", j);
                } else {
                    j2.putLong("chat_id", -j);
                }
                if (!eVar.getMessagesController().C(j2, nm3Var, null, null)) {
                    return true;
                }
            }
            eVar.getNotificationCenter().k(ov7.s, new Object[0]);
            gw1 gw1Var = new gw1(j2);
            ms4.a(gw1Var, (vl7) arrayList.get(0));
            nm3Var.presentFragment(gw1Var, true);
            gw1Var.bc(arrayList2);
            return true;
        }
        nsaVar.O1(true);
        int i6 = 0;
        while (i6 < arrayList.size()) {
            long j3 = ((vl7) arrayList.get(i6)).a;
            if (charSequence != null) {
                eVar.getSendMessagesHelper().q0(lga.b(charSequence.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            eVar.getSendMessagesHelper().p0(arrayList2, j3, false, false, true, 0, 0, null, -1, 0L, 0L, null);
            i6++;
            z3 = z3;
            undoView2 = undoView2;
        }
        boolean z4 = z3;
        UndoView undoView3 = undoView2;
        nm3Var.finishFragment();
        if (eVar instanceof ProfileActivity) {
            undoView = ((ProfileActivity) eVar).M;
        } else {
            undoView = undoView3;
        }
        if (undoView != null) {
            if (arrayList.size() == z4) {
                undoView.m(((vl7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                return z4;
            }
            undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
            return z4;
        }
        return z4;
    }

    @Override
    public final boolean u(nm3 nm3Var) {
        return false;
    }
}
