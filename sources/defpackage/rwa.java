package defpackage;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class rwa implements qx4, qr7, vo3 {
    public final m0b a;

    public rwa(m0b m0bVar) {
        this.a = m0bVar;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void a(String str) {
        this.a.B0(str);
    }

    public final void b(boolean z) {
        m0b m0bVar = this.a;
        if (!z) {
            m0bVar.requestLayout();
        }
        m0bVar.setVisibleHeight(m0bVar.B1);
    }

    @Override
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        UndoView undoView;
        m0b m0bVar = this.a;
        SparseArray[] sparseArrayArr = m0bVar.Q0;
        e eVar = m0bVar.i1;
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
                    arrayList2.add((ug7) sparseArrayArr[i3].get(num.intValue()));
                }
            }
            sparseArrayArr[i3].clear();
            i3--;
        }
        m0bVar.R0 = 0;
        m0bVar.q1(false);
        xza xzaVar = m0bVar.K;
        if (xzaVar != null) {
            xzaVar.x.clear();
        }
        UndoView undoView2 = null;
        if (arrayList.size() <= 1 && ((rr7) arrayList.get(0)).a != eVar.getUserConfig().e() && charSequence == null) {
            long j = ((rr7) arrayList.get(0)).a;
            Bundle m = xv2.m("scrollToTopOnResume", true);
            if (gl3.B(j)) {
                m.putInt("enc_id", (int) (j & 4294967295L));
            } else {
                if (gl3.D(j)) {
                    m.putLong("user_id", j);
                } else {
                    m.putLong("chat_id", -j);
                }
                if (!eVar.getMessagesController().C(m, bp3Var, null, null)) {
                    return true;
                }
            }
            eVar.getNotificationCenter().k(v18.s, new Object[0]);
            zw1 zw1Var = new zw1(m);
            lw4.a(zw1Var, (rr7) arrayList.get(0));
            bp3Var.presentFragment(zw1Var, true);
            zw1Var.ic(arrayList2);
            return true;
        }
        m0bVar.N1(true);
        int i6 = 0;
        while (i6 < arrayList.size()) {
            long j2 = ((rr7) arrayList.get(i6)).a;
            if (charSequence != null) {
                eVar.getSendMessagesHelper().q0(loa.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            eVar.getSendMessagesHelper().p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
            i6++;
            z3 = z3;
            undoView2 = undoView2;
        }
        boolean z4 = z3;
        UndoView undoView3 = undoView2;
        bp3Var.finishFragment();
        if (eVar instanceof ProfileActivity) {
            undoView = ((ProfileActivity) eVar).P;
        } else {
            undoView = undoView3;
        }
        if (undoView != null) {
            if (arrayList.size() == z4) {
                undoView.m(((rr7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                return z4;
            }
            undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
            return z4;
        }
        return z4;
    }

    @Override
    public final boolean v(bp3 bp3Var) {
        return false;
    }
}
