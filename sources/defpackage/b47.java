package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class b47 extends tb9 {
    public final i47 c;

    public b47(i47 i47Var) {
        this.c = i47Var;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(List list) {
        i47 i47Var = this.c;
        ArrayList arrayList = i47Var.c;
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
            p(!i47Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override
    public final int b() {
        i47 i47Var = this.c;
        int i = 1;
        return ((i47Var.c.isEmpty() || !i47Var.x) ? 0 : 0) + i47Var.c.size() + (!i47Var.B ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        i47 i47Var = this.c;
        if (i == 0 && !i47Var.B) {
            return 2;
        }
        if (i == b() - 1 && !i47Var.c.isEmpty() && i47Var.x) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        i47 i47Var = this.c;
        ArrayList arrayList = i47Var.c;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 == 0) {
            w37 w37Var = (w37) view;
            int i3 = i - (!i47Var.B ? 1 : 0);
            LongSparseArray longSparseArray = i47Var.d;
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
            if (i3 == arrayList.size() - 1 && !i47Var.x) {
                z = false;
            } else {
                z = true;
            }
            era eraVar = w37Var.d;
            w37Var.e = tL_chatInviteImporter;
            w37Var.f = z;
            w37Var.setWillNotDraw(!z);
            TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
            bc0 bc0Var = w37Var.a;
            bc0Var.q(user);
            w37Var.b.g(user, bc0Var);
            w37Var.c.l(rgc.r(user), false);
            String s = ue6.s(tL_chatInviteImporter.date, false);
            if (tL_chatInviteImporter.via_chatlist) {
                eraVar.l(ue6.M0(2131748815, null), false);
                return;
            }
            long j = tL_chatInviteImporter.approved_by;
            if (j == 0) {
                eraVar.l(ue6.a0("RequestedToJoinAt", null, 2131745877, s), false);
                return;
            }
            TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
            if (user2 != null) {
                eraVar.l(ue6.a0("AddedBy", null, 2131754354, rgc.k(user2, true), s), false);
            } else {
                eraVar.l("", false);
            }
        } else if (i2 == 2) {
            view.requestLayout();
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        w37 w37Var;
        i47 i47Var = this.c;
        boolean z = i47Var.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        w37Var = new w37(viewGroup.getContext(), i47Var, z);
                    } else {
                        e eVar = i47Var.g;
                        um2 um2Var = new um2(eVar.getParentActivity(), eVar.getResourceProvider(), (byte) 2);
                        if (i47Var.B) {
                            cub.h(etb.d6, eVar.getResourceProvider(), um2Var);
                        }
                        um2Var.e(etb.d6, etb.a7, -1);
                        um2Var.setViewType(15);
                        um2Var.setMemberRequestButton(z);
                        um2Var.setIsSingleCell(true);
                        um2Var.setItemsCount(1);
                        um2Var.setTag(-33024);
                        w37Var = um2Var;
                    }
                } else {
                    w37Var = new View(viewGroup.getContext());
                }
            } else {
                u72 u72Var = new u72(viewGroup.getContext(), (byte) 12);
                u72Var.setTag(-33024);
                w37Var = u72Var;
            }
        } else {
            w37Var = new View(viewGroup.getContext());
        }
        return new zc9(w37Var);
    }
}
