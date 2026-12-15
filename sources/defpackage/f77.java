package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class f77 extends fg9 {
    public final m77 c;

    public f77(m77 m77Var) {
        this.c = m77Var;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        if (hh9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(List list) {
        m77 m77Var = this.c;
        ArrayList arrayList = m77Var.c;
        boolean isEmpty = arrayList.isEmpty();
        int i = 0;
        while (i < list.size()) {
            long j = ((TLRPC.TL_chatInviteImporter) list.get(i)).user_id;
            int i2 = i + 1;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                } else if (((TLRPC.TL_chatInviteImporter) list.get(i2)).user_id == j) {
                    list.remove(i);
                    i--;
                    break;
                } else {
                    i2++;
                }
            }
            i++;
        }
        arrayList.clear();
        arrayList.addAll(list);
        if (isEmpty) {
            p(!m77Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override
    public final int b() {
        m77 m77Var = this.c;
        int i = 1;
        return ((m77Var.c.isEmpty() || !m77Var.x) ? 0 : 0) + m77Var.c.size() + (!m77Var.B ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        m77 m77Var = this.c;
        if (i == 0 && !m77Var.B) {
            return 2;
        }
        if (i == b() - 1 && !m77Var.c.isEmpty() && m77Var.x) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        m77 m77Var = this.c;
        ArrayList arrayList = m77Var.c;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 == 0) {
            a77 a77Var = (a77) view;
            int i3 = i - (!m77Var.B ? 1 : 0);
            LongSparseArray longSparseArray = m77Var.d;
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
            if (i3 == arrayList.size() - 1 && !m77Var.x) {
                z = false;
            } else {
                z = true;
            }
            yva yvaVar = a77Var.d;
            a77Var.e = tL_chatInviteImporter;
            a77Var.f = z;
            a77Var.setWillNotDraw(!z);
            TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
            ad0 ad0Var = a77Var.a;
            ad0Var.q(user);
            a77Var.b.g(user, ad0Var);
            a77Var.c.l(wlc.r(user), false);
            String s = ki6.s(tL_chatInviteImporter.date, false);
            if (tL_chatInviteImporter.via_chatlist) {
                yvaVar.l(ki6.M0(2131748790, null), false);
                return;
            }
            long j = tL_chatInviteImporter.approved_by;
            if (j == 0) {
                yvaVar.l(ki6.a0("RequestedToJoinAt", null, 2131745800, s), false);
                return;
            }
            TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
            if (user2 != null) {
                yvaVar.l(ki6.a0("AddedBy", null, 2131754354, wlc.k(user2, true), s), false);
            } else {
                yvaVar.l("", false);
            }
        } else if (i2 == 2) {
            view.requestLayout();
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        a77 a77Var;
        m77 m77Var = this.c;
        boolean z = m77Var.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        a77Var = new a77(viewGroup.getContext(), m77Var, z);
                    } else {
                        e eVar = m77Var.g;
                        do2 do2Var = new do2(eVar.getParentActivity(), eVar.getResourceProvider(), (byte) 2);
                        if (m77Var.B) {
                            izb.h(gyb.X5, eVar.getResourceProvider(), do2Var);
                        }
                        do2Var.e(gyb.X5, gyb.U6, -1);
                        do2Var.setViewType(15);
                        do2Var.setMemberRequestButton(z);
                        do2Var.setIsSingleCell(true);
                        do2Var.setItemsCount(1);
                        do2Var.setTag(-33024);
                        a77Var = do2Var;
                    }
                } else {
                    a77Var = new View(viewGroup.getContext());
                }
            } else {
                n82 n82Var = new n82(viewGroup.getContext(), (byte) 12);
                n82Var.setTag(-33024);
                a77Var = n82Var;
            }
        } else {
            a77Var = new View(viewGroup.getContext());
        }
        return new hh9(a77Var);
    }
}
