package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class v47 extends lc9 {
    public final c57 c;

    public v47(c57 c57Var) {
        this.c = c57Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(List list) {
        c57 c57Var = this.c;
        ArrayList arrayList = c57Var.c;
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
            p(!c57Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override
    public final int b() {
        c57 c57Var = this.c;
        int i = 1;
        return ((c57Var.c.isEmpty() || !c57Var.x) ? 0 : 0) + c57Var.c.size() + (!c57Var.B ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        c57 c57Var = this.c;
        if (i == 0 && !c57Var.B) {
            return 2;
        }
        if (i == b() - 1 && !c57Var.c.isEmpty() && c57Var.x) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        c57 c57Var = this.c;
        ArrayList arrayList = c57Var.c;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            q47 q47Var = (q47) view;
            int i3 = i - (!c57Var.B ? 1 : 0);
            LongSparseArray longSparseArray = c57Var.d;
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
            if (i3 == arrayList.size() - 1 && !c57Var.x) {
                z = false;
            } else {
                z = true;
            }
            ura uraVar = q47Var.d;
            q47Var.e = tL_chatInviteImporter;
            q47Var.f = z;
            q47Var.setWillNotDraw(!z);
            TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
            oc0 oc0Var = q47Var.a;
            oc0Var.q(user);
            q47Var.b.g(user, oc0Var);
            q47Var.c.l(mhc.r(user), false);
            String s = pf6.s(tL_chatInviteImporter.date, false);
            if (tL_chatInviteImporter.via_chatlist) {
                uraVar.l(pf6.M0(2131748815, null), false);
                return;
            }
            long j = tL_chatInviteImporter.approved_by;
            if (j == 0) {
                uraVar.l(pf6.a0("RequestedToJoinAt", null, 2131745874, s), false);
                return;
            }
            TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
            if (user2 != null) {
                uraVar.l(pf6.a0("AddedBy", null, 2131754354, mhc.k(user2, true), s), false);
            } else {
                uraVar.l("", false);
            }
        } else if (i2 == 2) {
            view.requestLayout();
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        q47 q47Var;
        c57 c57Var = this.c;
        boolean z = c57Var.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        q47Var = new q47(viewGroup.getContext(), c57Var, z);
                    } else {
                        e eVar = c57Var.g;
                        in2 in2Var = new in2(eVar.getParentActivity(), eVar.getResourceProvider(), (byte) 2);
                        if (c57Var.B) {
                            vub.h(xtb.d6, eVar.getResourceProvider(), in2Var);
                        }
                        in2Var.e(xtb.d6, xtb.a7, -1);
                        in2Var.setViewType(15);
                        in2Var.setMemberRequestButton(z);
                        in2Var.setIsSingleCell(true);
                        in2Var.setItemsCount(1);
                        in2Var.setTag(-33024);
                        q47Var = in2Var;
                    }
                } else {
                    q47Var = new View(viewGroup.getContext());
                }
            } else {
                h82 h82Var = new h82(viewGroup.getContext(), (byte) 12);
                h82Var.setTag(-33024);
                q47Var = h82Var;
            }
        } else {
            q47Var = new View(viewGroup.getContext());
        }
        return new pd9(q47Var);
    }
}
