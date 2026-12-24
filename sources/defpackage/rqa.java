package defpackage;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class rqa implements ut4, cn7, im3 {
    public final kua a;

    public rqa(kua kuaVar) {
        this.a = kuaVar;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final void a(String str) {
        this.a.C0(str);
    }

    public final void b(boolean z) {
        kua kuaVar = this.a;
        if (!z) {
            kuaVar.requestLayout();
        }
        kuaVar.setVisibleHeight(kuaVar.A1);
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
        UndoView undoView;
        kua kuaVar = this.a;
        SparseArray[] sparseArrayArr = kuaVar.P0;
        e eVar = kuaVar.h1;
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
                    arrayList2.add((fc7) sparseArrayArr[i3].get(num.intValue()));
                }
            }
            sparseArrayArr[i3].clear();
            i3--;
        }
        kuaVar.Q0 = 0;
        kuaVar.r1(false);
        vta vtaVar = kuaVar.H;
        if (vtaVar != null) {
            vtaVar.x.clear();
        }
        UndoView undoView2 = null;
        if (arrayList.size() <= 1 && ((dn7) arrayList.get(0)).a != eVar.getUserConfig().e() && charSequence == null) {
            long j = ((dn7) arrayList.get(0)).a;
            Bundle j2 = xu2.j("scrollToTopOnResume", true);
            if (qi3.B(j)) {
                j2.putInt("enc_id", (int) (j & 4294967295L));
            } else {
                if (qi3.D(j)) {
                    j2.putLong("user_id", j);
                } else {
                    j2.putLong("chat_id", -j);
                }
                if (!eVar.getMessagesController().C(j2, om3Var, null, null)) {
                    return true;
                }
            }
            eVar.getNotificationCenter().k(xw7.s, new Object[0]);
            zv1 zv1Var = new zv1(j2);
            ps4.a(zv1Var, (dn7) arrayList.get(0));
            om3Var.presentFragment(zv1Var, true);
            zv1Var.ec(arrayList2);
            return true;
        }
        kuaVar.O1(true);
        int i6 = 0;
        while (i6 < arrayList.size()) {
            long j3 = ((dn7) arrayList.get(i6)).a;
            if (charSequence != null) {
                eVar.getSendMessagesHelper().q0(nia.b(charSequence.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            eVar.getSendMessagesHelper().p0(arrayList2, j3, false, false, true, 0, 0, null, -1, 0L, 0L, null);
            i6++;
            z3 = z3;
            undoView2 = undoView2;
        }
        boolean z4 = z3;
        UndoView undoView3 = undoView2;
        om3Var.finishFragment();
        if (eVar instanceof ProfileActivity) {
            undoView = ((ProfileActivity) eVar).M;
        } else {
            undoView = undoView3;
        }
        if (undoView != null) {
            if (arrayList.size() == z4) {
                undoView.m(((dn7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                return z4;
            }
            undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
            return z4;
        }
        return z4;
    }

    @Override
    public final boolean t(om3 om3Var) {
        return false;
    }
}
