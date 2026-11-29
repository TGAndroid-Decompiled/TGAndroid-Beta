package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class v27 extends t99 {
    public final c37 c;

    public v27(c37 c37Var) {
        this.c = c37Var;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(List list) {
        c37 c37Var = this.c;
        ArrayList arrayList = c37Var.c;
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
            p(!c37Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override
    public final int b() {
        c37 c37Var = this.c;
        int i = 1;
        return ((c37Var.c.isEmpty() || !c37Var.x) ? 0 : 0) + c37Var.c.size() + (!c37Var.B ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        c37 c37Var = this.c;
        if (i == 0 && !c37Var.B) {
            return 2;
        }
        if (i == b() - 1 && !c37Var.c.isEmpty() && c37Var.x) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        c37 c37Var = this.c;
        ArrayList arrayList = c37Var.c;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 == 0) {
            q27 q27Var = (q27) view;
            int i3 = i - (!c37Var.B ? 1 : 0);
            LongSparseArray longSparseArray = c37Var.d;
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
            if (i3 == arrayList.size() - 1 && !c37Var.x) {
                z = false;
            } else {
                z = true;
            }
            yoa yoaVar = q27Var.d;
            q27Var.e = tL_chatInviteImporter;
            q27Var.f = z;
            q27Var.setWillNotDraw(!z);
            TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
            rc0 rc0Var = q27Var.a;
            rc0Var.q(user);
            q27Var.b.g(user, rc0Var);
            q27Var.c.l(nec.r(user), false);
            String s = nd6.s(tL_chatInviteImporter.date, false);
            if (tL_chatInviteImporter.via_chatlist) {
                yoaVar.l(nd6.M0(2131748791, null), false);
                return;
            }
            long j = tL_chatInviteImporter.approved_by;
            if (j == 0) {
                yoaVar.l(nd6.a0("RequestedToJoinAt", null, 2131745855, s), false);
                return;
            }
            TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
            if (user2 != null) {
                yoaVar.l(nd6.a0("AddedBy", null, 2131754354, nec.k(user2, true), s), false);
            } else {
                yoaVar.l("", false);
            }
        } else if (i2 == 2) {
            view.requestLayout();
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        q27 q27Var;
        c37 c37Var = this.c;
        boolean z = c37Var.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        q27Var = new q27(viewGroup.getContext(), c37Var, z);
                    } else {
                        e eVar = c37Var.g;
                        ym2 ym2Var = new ym2(eVar.getParentActivity(), eVar.getResourceProvider(), (byte) 2);
                        if (c37Var.B) {
                            asb.h(brb.d6, eVar.getResourceProvider(), ym2Var);
                        }
                        ym2Var.e(brb.d6, brb.a7, -1);
                        ym2Var.setViewType(15);
                        ym2Var.setMemberRequestButton(z);
                        ym2Var.setIsSingleCell(true);
                        ym2Var.setItemsCount(1);
                        ym2Var.setTag(-33024);
                        q27Var = ym2Var;
                    }
                } else {
                    q27Var = new View(viewGroup.getContext());
                }
            } else {
                w72 w72Var = new w72(viewGroup.getContext(), (byte) 12);
                w72Var.setTag(-33024);
                q27Var = w72Var;
            }
        } else {
            q27Var = new View(viewGroup.getContext());
        }
        return new xa9(q27Var);
    }
}
