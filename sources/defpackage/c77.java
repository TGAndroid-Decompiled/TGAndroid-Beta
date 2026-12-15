package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class c77 extends cg9 {
    public final j77 c;

    public c77(j77 j77Var) {
        this.c = j77Var;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(List list) {
        j77 j77Var = this.c;
        ArrayList arrayList = j77Var.c;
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
            p(!j77Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override
    public final int b() {
        j77 j77Var = this.c;
        int i = 1;
        return ((j77Var.c.isEmpty() || !j77Var.x) ? 0 : 0) + j77Var.c.size() + (!j77Var.B ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        j77 j77Var = this.c;
        if (i == 0 && !j77Var.B) {
            return 2;
        }
        if (i == b() - 1 && !j77Var.c.isEmpty() && j77Var.x) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        j77 j77Var = this.c;
        ArrayList arrayList = j77Var.c;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 == 0) {
            x67 x67Var = (x67) view;
            int i3 = i - (!j77Var.B ? 1 : 0);
            LongSparseArray longSparseArray = j77Var.d;
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
            if (i3 == arrayList.size() - 1 && !j77Var.x) {
                z = false;
            } else {
                z = true;
            }
            vva vvaVar = x67Var.d;
            x67Var.e = tL_chatInviteImporter;
            x67Var.f = z;
            x67Var.setWillNotDraw(!z);
            TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
            ad0 ad0Var = x67Var.a;
            ad0Var.q(user);
            x67Var.b.g(user, ad0Var);
            x67Var.c.l(rlc.r(user), false);
            String s = hi6.s(tL_chatInviteImporter.date, false);
            if (tL_chatInviteImporter.via_chatlist) {
                vvaVar.l(hi6.M0(2131748790, null), false);
                return;
            }
            long j = tL_chatInviteImporter.approved_by;
            if (j == 0) {
                vvaVar.l(hi6.a0("RequestedToJoinAt", null, 2131745800, s), false);
                return;
            }
            TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
            if (user2 != null) {
                vvaVar.l(hi6.a0("AddedBy", null, 2131754354, rlc.k(user2, true), s), false);
            } else {
                vvaVar.l("", false);
            }
        } else if (i2 == 2) {
            view.requestLayout();
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        x67 x67Var;
        j77 j77Var = this.c;
        boolean z = j77Var.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        x67Var = new x67(viewGroup.getContext(), j77Var, z);
                    } else {
                        e eVar = j77Var.g;
                        do2 do2Var = new do2(eVar.getParentActivity(), eVar.getResourceProvider(), (byte) 2);
                        if (j77Var.B) {
                            ezb.h(cyb.X5, eVar.getResourceProvider(), do2Var);
                        }
                        do2Var.e(cyb.X5, cyb.U6, -1);
                        do2Var.setViewType(15);
                        do2Var.setMemberRequestButton(z);
                        do2Var.setIsSingleCell(true);
                        do2Var.setItemsCount(1);
                        do2Var.setTag(-33024);
                        x67Var = do2Var;
                    }
                } else {
                    x67Var = new View(viewGroup.getContext());
                }
            } else {
                n82 n82Var = new n82(viewGroup.getContext(), (byte) 12);
                n82Var.setTag(-33024);
                x67Var = n82Var;
            }
        } else {
            x67Var = new View(viewGroup.getContext());
        }
        return new eh9(x67Var);
    }
}
