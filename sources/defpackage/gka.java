package defpackage;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class gka implements vr4, ti7, sk3 {
    public final foa a;

    public gka(foa foaVar) {
        this.a = foaVar;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void a(String str) {
        this.a.w0(str);
    }

    public final void b(boolean z) {
        foa foaVar = this.a;
        if (!z) {
            foaVar.requestLayout();
        }
        foaVar.setVisibleHeight(foaVar.Q1);
    }

    @Override
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, y4c y4cVar) {
        UndoView undoView;
        foa foaVar = this.a;
        SparseArray[] sparseArrayArr = foaVar.c1;
        e eVar = foaVar.y1;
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
                    arrayList2.add((z77) sparseArrayArr[i3].get(num.intValue()));
                }
            }
            sparseArrayArr[i3].clear();
            i3--;
        }
        foaVar.d1 = 0;
        foaVar.l1(false);
        qna qnaVar = foaVar.U;
        if (qnaVar != null) {
            qnaVar.x.clear();
        }
        UndoView undoView2 = null;
        if (arrayList.size() <= 1 && ((ui7) arrayList.get(0)).a != eVar.getUserConfig().e() && charSequence == null) {
            long j = ((ui7) arrayList.get(0)).a;
            Bundle l = et2.l("scrollToTopOnResume", true);
            if (bh3.B(j)) {
                l.putInt("enc_id", (int) (j & 4294967295L));
            } else {
                if (bh3.D(j)) {
                    l.putLong("user_id", j);
                } else {
                    l.putLong("chat_id", -j);
                }
                if (!eVar.getMessagesController().C(l, yk3Var, null, null)) {
                    return true;
                }
            }
            eVar.getNotificationCenter().k(or7.s, new Object[0]);
            ov1 ov1Var = new ov1(l);
            qq4.a(ov1Var, (ui7) arrayList.get(0));
            yk3Var.presentFragment(ov1Var, true);
            ov1Var.bc(arrayList2);
            return true;
        }
        foaVar.J1(true);
        int i6 = 0;
        while (i6 < arrayList.size()) {
            long j2 = ((ui7) arrayList.get(i6)).a;
            if (charSequence != null) {
                eVar.getSendMessagesHelper().q0(mca.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            eVar.getSendMessagesHelper().p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
            i6++;
            z3 = z3;
            undoView2 = undoView2;
        }
        boolean z4 = z3;
        UndoView undoView3 = undoView2;
        yk3Var.finishFragment();
        if (eVar instanceof ProfileActivity) {
            undoView = ((ProfileActivity) eVar).M;
        } else {
            undoView = undoView3;
        }
        if (undoView != null) {
            if (arrayList.size() == z4) {
                undoView.m(((ui7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                return z4;
            }
            undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
            return z4;
        }
        return z4;
    }

    @Override
    public final boolean s(yk3 yk3Var) {
        return false;
    }
}
