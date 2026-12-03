package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class u47 extends kc9 {
    public final b57 c;

    public u47(b57 b57Var) {
        this.c = b57Var;
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(List list) {
        b57 b57Var = this.c;
        ArrayList arrayList = b57Var.c;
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
            p(!b57Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override
    public final int b() {
        b57 b57Var = this.c;
        int i = 1;
        return ((b57Var.c.isEmpty() || !b57Var.x) ? 0 : 0) + b57Var.c.size() + (!b57Var.B ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        b57 b57Var = this.c;
        if (i == 0 && !b57Var.B) {
            return 2;
        }
        if (i == b() - 1 && !b57Var.c.isEmpty() && b57Var.x) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        boolean z;
        b57 b57Var = this.c;
        ArrayList arrayList = b57Var.c;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 == 0) {
            p47 p47Var = (p47) view;
            int i3 = i - (!b57Var.B ? 1 : 0);
            LongSparseArray longSparseArray = b57Var.d;
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
            if (i3 == arrayList.size() - 1 && !b57Var.x) {
                z = false;
            } else {
                z = true;
            }
            tra traVar = p47Var.d;
            p47Var.e = tL_chatInviteImporter;
            p47Var.f = z;
            p47Var.setWillNotDraw(!z);
            TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
            oc0 oc0Var = p47Var.a;
            oc0Var.q(user);
            p47Var.b.g(user, oc0Var);
            p47Var.c.l(lhc.r(user), false);
            String s = of6.s(tL_chatInviteImporter.date, false);
            if (tL_chatInviteImporter.via_chatlist) {
                traVar.l(of6.M0(2131748815, null), false);
                return;
            }
            long j = tL_chatInviteImporter.approved_by;
            if (j == 0) {
                traVar.l(of6.a0("RequestedToJoinAt", null, 2131745874, s), false);
                return;
            }
            TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
            if (user2 != null) {
                traVar.l(of6.a0("AddedBy", null, 2131754354, lhc.k(user2, true), s), false);
            } else {
                traVar.l("", false);
            }
        } else if (i2 == 2) {
            view.requestLayout();
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        p47 p47Var;
        b57 b57Var = this.c;
        boolean z = b57Var.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        p47Var = new p47(viewGroup.getContext(), b57Var, z);
                    } else {
                        e eVar = b57Var.g;
                        in2 in2Var = new in2(eVar.getParentActivity(), eVar.getResourceProvider(), (byte) 2);
                        if (b57Var.B) {
                            uub.h(wtb.d6, eVar.getResourceProvider(), in2Var);
                        }
                        in2Var.e(wtb.d6, wtb.a7, -1);
                        in2Var.setViewType(15);
                        in2Var.setMemberRequestButton(z);
                        in2Var.setIsSingleCell(true);
                        in2Var.setItemsCount(1);
                        in2Var.setTag(-33024);
                        p47Var = in2Var;
                    }
                } else {
                    p47Var = new View(viewGroup.getContext());
                }
            } else {
                h82 h82Var = new h82(viewGroup.getContext(), (byte) 12);
                h82Var.setTag(-33024);
                p47Var = h82Var;
            }
        } else {
            p47Var = new View(viewGroup.getContext());
        }
        return new od9(p47Var);
    }
}
