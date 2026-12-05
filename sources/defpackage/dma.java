package defpackage;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class dma implements ys4, yj7, ll3 {
    public final bqa a;

    public dma(bqa bqaVar) {
        this.a = bqaVar;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void a(String str) {
        this.a.A0(str);
    }

    public final void b(boolean z) {
        bqa bqaVar = this.a;
        if (!z) {
            bqaVar.requestLayout();
        }
        bqaVar.setVisibleHeight(bqaVar.S1);
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f7c f7cVar) {
        UndoView undoView;
        bqa bqaVar = this.a;
        SparseArray[] sparseArrayArr = bqaVar.c1;
        e eVar = bqaVar.y1;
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
                    arrayList2.add((e97) sparseArrayArr[i3].get(num.intValue()));
                }
            }
            sparseArrayArr[i3].clear();
            i3--;
        }
        bqaVar.d1 = 0;
        bqaVar.p1(false);
        mpa mpaVar = bqaVar.U;
        if (mpaVar != null) {
            mpaVar.x.clear();
        }
        UndoView undoView2 = null;
        if (arrayList.size() <= 1 && ((zj7) arrayList.get(0)).a != eVar.getUserConfig().e() && charSequence == null) {
            long j = ((zj7) arrayList.get(0)).a;
            Bundle l = zt2.l("scrollToTopOnResume", true);
            if (uh3.B(j)) {
                l.putInt("enc_id", (int) (j & 4294967295L));
            } else {
                if (uh3.D(j)) {
                    l.putLong("user_id", j);
                } else {
                    l.putLong("chat_id", -j);
                }
                if (!eVar.getMessagesController().C(l, rl3Var, null, null)) {
                    return true;
                }
            }
            eVar.getNotificationCenter().k(rt7.s, new Object[0]);
            bw1 bw1Var = new bw1(l);
            tr4.a(bw1Var, (zj7) arrayList.get(0));
            rl3Var.presentFragment(bw1Var, true);
            bw1Var.cc(arrayList2);
            return true;
        }
        bqaVar.O1(true);
        int i6 = 0;
        while (i6 < arrayList.size()) {
            long j2 = ((zj7) arrayList.get(i6)).a;
            if (charSequence != null) {
                eVar.getSendMessagesHelper().q0(iea.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            eVar.getSendMessagesHelper().p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
            i6++;
            z3 = z3;
            undoView2 = undoView2;
        }
        boolean z4 = z3;
        UndoView undoView3 = undoView2;
        rl3Var.finishFragment();
        if (eVar instanceof ProfileActivity) {
            undoView = ((ProfileActivity) eVar).M;
        } else {
            undoView = undoView3;
        }
        if (undoView != null) {
            if (arrayList.size() == z4) {
                undoView.m(((zj7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                return z4;
            }
            undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
            return z4;
        }
        return z4;
    }

    @Override
    public final boolean t(rl3 rl3Var) {
        return false;
    }
}
