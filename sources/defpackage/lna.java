package defpackage;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class lna implements gt4, kl7, vl3 {
    public final kra a;

    public lna(kra kraVar) {
        this.a = kraVar;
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
        kra kraVar = this.a;
        if (!z) {
            kraVar.requestLayout();
        }
        kraVar.setVisibleHeight(kraVar.S1);
    }

    @Override
    public final boolean r(bm3 bm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f8c f8cVar) {
        UndoView undoView;
        kra kraVar = this.a;
        SparseArray[] sparseArrayArr = kraVar.c1;
        e eVar = kraVar.y1;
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
                    arrayList2.add((pa7) sparseArrayArr[i3].get(num.intValue()));
                }
            }
            sparseArrayArr[i3].clear();
            i3--;
        }
        kraVar.d1 = 0;
        kraVar.p1(false);
        vqa vqaVar = kraVar.U;
        if (vqaVar != null) {
            vqaVar.x.clear();
        }
        UndoView undoView2 = null;
        if (arrayList.size() <= 1 && ((ll7) arrayList.get(0)).a != eVar.getUserConfig().e() && charSequence == null) {
            long j = ((ll7) arrayList.get(0)).a;
            Bundle k = lu2.k("scrollToTopOnResume", true);
            if (gi3.B(j)) {
                k.putInt("enc_id", (int) (j & 4294967295L));
            } else {
                if (gi3.D(j)) {
                    k.putLong("user_id", j);
                } else {
                    k.putLong("chat_id", -j);
                }
                if (!eVar.getMessagesController().C(k, bm3Var, null, null)) {
                    return true;
                }
            }
            eVar.getNotificationCenter().k(dv7.s, new Object[0]);
            kw1 kw1Var = new kw1(k);
            bs4.a(kw1Var, (ll7) arrayList.get(0));
            bm3Var.presentFragment(kw1Var, true);
            kw1Var.dc(arrayList2);
            return true;
        }
        kraVar.O1(true);
        int i6 = 0;
        while (i6 < arrayList.size()) {
            long j2 = ((ll7) arrayList.get(i6)).a;
            if (charSequence != null) {
                eVar.getSendMessagesHelper().q0(ofa.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            eVar.getSendMessagesHelper().p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
            i6++;
            z3 = z3;
            undoView2 = undoView2;
        }
        boolean z4 = z3;
        UndoView undoView3 = undoView2;
        bm3Var.finishFragment();
        if (eVar instanceof ProfileActivity) {
            undoView = ((ProfileActivity) eVar).M;
        } else {
            undoView = undoView3;
        }
        if (undoView != null) {
            if (arrayList.size() == z4) {
                undoView.m(((ll7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                return z4;
            }
            undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
            return z4;
        }
        return z4;
    }

    @Override
    public final boolean u(bm3 bm3Var) {
        return false;
    }
}
