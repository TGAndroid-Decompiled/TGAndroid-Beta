package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class q67 extends gf9 {
    public final x67 c;

    public q67(x67 x67Var) {
        this.c = x67Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(List list) {
        x67 x67Var = this.c;
        ArrayList arrayList = x67Var.c;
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
            p(!x67Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override
    public final int b() {
        x67 x67Var = this.c;
        int i = 1;
        return ((x67Var.c.isEmpty() || !x67Var.x) ? 0 : 0) + x67Var.c.size() + (!x67Var.B ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        x67 x67Var = this.c;
        if (i == 0 && !x67Var.B) {
            return 2;
        }
        if (i == b() - 1 && !x67Var.c.isEmpty() && x67Var.x) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        x67 x67Var = this.c;
        ArrayList arrayList = x67Var.c;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 == 0) {
            l67 l67Var = (l67) view;
            int i3 = i - (!x67Var.B ? 1 : 0);
            LongSparseArray longSparseArray = x67Var.d;
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
            if (i3 == arrayList.size() - 1 && !x67Var.x) {
                z = false;
            } else {
                z = true;
            }
            qua quaVar = l67Var.d;
            l67Var.e = tL_chatInviteImporter;
            l67Var.f = z;
            l67Var.setWillNotDraw(!z);
            TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
            zc0 zc0Var = l67Var.a;
            zc0Var.q(user);
            l67Var.b.g(user, zc0Var);
            l67Var.c.l(bkc.r(user), false);
            String s = kh6.s(tL_chatInviteImporter.date, false);
            if (tL_chatInviteImporter.via_chatlist) {
                quaVar.l(kh6.M0(2131748807, null), false);
                return;
            }
            long j = tL_chatInviteImporter.approved_by;
            if (j == 0) {
                quaVar.l(kh6.a0("RequestedToJoinAt", null, 2131745824, s), false);
                return;
            }
            TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
            if (user2 != null) {
                quaVar.l(kh6.a0("AddedBy", null, 2131754354, bkc.k(user2, true), s), false);
            } else {
                quaVar.l("", false);
            }
        } else if (i2 == 2) {
            view.requestLayout();
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        l67 l67Var;
        x67 x67Var = this.c;
        boolean z = x67Var.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        l67Var = new l67(viewGroup.getContext(), x67Var, z);
                    } else {
                        e eVar = x67Var.g;
                        rn2 rn2Var = new rn2(eVar.getParentActivity(), eVar.getResourceProvider(), (byte) 2);
                        if (x67Var.B) {
                            lxb.h(nwb.d6, eVar.getResourceProvider(), rn2Var);
                        }
                        rn2Var.e(nwb.d6, nwb.a7, -1);
                        rn2Var.setViewType(15);
                        rn2Var.setMemberRequestButton(z);
                        rn2Var.setIsSingleCell(true);
                        rn2Var.setItemsCount(1);
                        rn2Var.setTag(-33024);
                        l67Var = rn2Var;
                    }
                } else {
                    l67Var = new View(viewGroup.getContext());
                }
            } else {
                q82 q82Var = new q82(viewGroup.getContext(), (byte) 12);
                q82Var.setTag(-33024);
                l67Var = q82Var;
            }
        } else {
            l67Var = new View(viewGroup.getContext());
        }
        return new ig9(l67Var);
    }
}
