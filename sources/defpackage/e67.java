package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class e67 extends xe9 {
    public final l67 c;

    public e67(l67 l67Var) {
        this.c = l67Var;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(List list) {
        l67 l67Var = this.c;
        ArrayList arrayList = l67Var.c;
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
            p(!l67Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override
    public final int b() {
        l67 l67Var = this.c;
        int i = 1;
        return ((l67Var.c.isEmpty() || !l67Var.x) ? 0 : 0) + l67Var.c.size() + (!l67Var.B ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        l67 l67Var = this.c;
        if (i == 0 && !l67Var.B) {
            return 2;
        }
        if (i == b() - 1 && !l67Var.c.isEmpty() && l67Var.x) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        l67 l67Var = this.c;
        ArrayList arrayList = l67Var.c;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 == 0) {
            z57 z57Var = (z57) view;
            int i3 = i - (!l67Var.B ? 1 : 0);
            LongSparseArray longSparseArray = l67Var.d;
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
            if (i3 == arrayList.size() - 1 && !l67Var.x) {
                z = false;
            } else {
                z = true;
            }
            kua kuaVar = z57Var.d;
            z57Var.e = tL_chatInviteImporter;
            z57Var.f = z;
            z57Var.setWillNotDraw(!z);
            TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
            zc0 zc0Var = z57Var.a;
            zc0Var.q(user);
            z57Var.b.g(user, zc0Var);
            z57Var.c.l(rjc.r(user), false);
            String s = jh6.s(tL_chatInviteImporter.date, false);
            if (tL_chatInviteImporter.via_chatlist) {
                kuaVar.l(jh6.M0(2131748799, null), false);
                return;
            }
            long j = tL_chatInviteImporter.approved_by;
            if (j == 0) {
                kuaVar.l(jh6.a0("RequestedToJoinAt", null, 2131745816, s), false);
                return;
            }
            TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
            if (user2 != null) {
                kuaVar.l(jh6.a0("AddedBy", null, 2131754354, rjc.k(user2, true), s), false);
            } else {
                kuaVar.l("", false);
            }
        } else if (i2 == 2) {
            view.requestLayout();
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        z57 z57Var;
        l67 l67Var = this.c;
        boolean z = l67Var.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        z57Var = new z57(viewGroup.getContext(), l67Var, z);
                    } else {
                        e eVar = l67Var.g;
                        rn2 rn2Var = new rn2(eVar.getParentActivity(), eVar.getResourceProvider(), (byte) 2);
                        if (l67Var.B) {
                            hxb.h(jwb.d6, eVar.getResourceProvider(), rn2Var);
                        }
                        rn2Var.e(jwb.d6, jwb.a7, -1);
                        rn2Var.setViewType(15);
                        rn2Var.setMemberRequestButton(z);
                        rn2Var.setIsSingleCell(true);
                        rn2Var.setItemsCount(1);
                        rn2Var.setTag(-33024);
                        z57Var = rn2Var;
                    }
                } else {
                    z57Var = new View(viewGroup.getContext());
                }
            } else {
                n82 n82Var = new n82(viewGroup.getContext(), (byte) 12);
                n82Var.setTag(-33024);
                z57Var = n82Var;
            }
        } else {
            z57Var = new View(viewGroup.getContext());
        }
        return new zf9(z57Var);
    }
}
