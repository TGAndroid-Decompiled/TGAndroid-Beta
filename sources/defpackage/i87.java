package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class i87 extends ai9 {
    public final p87 c;

    public i87(p87 p87Var) {
        this.c = p87Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(List list) {
        p87 p87Var = this.c;
        ArrayList arrayList = p87Var.c;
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
            p(!p87Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override
    public final int b() {
        p87 p87Var = this.c;
        int i = 1;
        return ((p87Var.c.isEmpty() || !p87Var.x) ? 0 : 0) + p87Var.c.size() + (!p87Var.B ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        p87 p87Var = this.c;
        if (i == 0 && !p87Var.B) {
            return 2;
        }
        if (i == b() - 1 && !p87Var.c.isEmpty() && p87Var.x) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        p87 p87Var = this.c;
        ArrayList arrayList = p87Var.c;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 == 0) {
            d87 d87Var = (d87) view;
            int i3 = i - (!p87Var.B ? 1 : 0);
            LongSparseArray longSparseArray = p87Var.d;
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
            if (i3 == arrayList.size() - 1 && !p87Var.x) {
                z = false;
            } else {
                z = true;
            }
            xxa xxaVar = d87Var.d;
            d87Var.e = tL_chatInviteImporter;
            d87Var.f = z;
            d87Var.setWillNotDraw(!z);
            TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
            ad0 ad0Var = d87Var.a;
            ad0Var.q(user);
            d87Var.b.g(user, ad0Var);
            d87Var.c.l(moc.r(user), false);
            String s = wi6.s(tL_chatInviteImporter.date, false);
            if (tL_chatInviteImporter.via_chatlist) {
                xxaVar.l(wi6.M0(2131748741, null), false);
                return;
            }
            long j = tL_chatInviteImporter.approved_by;
            if (j == 0) {
                xxaVar.l(wi6.a0("RequestedToJoinAt", null, 2131745750, s), false);
                return;
            }
            TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
            if (user2 != null) {
                xxaVar.l(wi6.a0("AddedBy", null, 2131754354, moc.k(user2, true), s), false);
            } else {
                xxaVar.l("", false);
            }
        } else if (i2 == 2) {
            view.requestLayout();
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        d87 d87Var;
        p87 p87Var = this.c;
        boolean z = p87Var.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        d87Var = new d87(viewGroup.getContext(), p87Var, z);
                    } else {
                        e eVar = p87Var.g;
                        bo2 bo2Var = new bo2(eVar.getParentActivity(), eVar.getResourceProvider(), (byte) 2);
                        if (p87Var.B) {
                            r1c.h(p0c.X5, eVar.getResourceProvider(), bo2Var);
                        }
                        bo2Var.e(p0c.X5, p0c.U6, -1);
                        bo2Var.setViewType(15);
                        bo2Var.setMemberRequestButton(z);
                        bo2Var.setIsSingleCell(true);
                        bo2Var.setItemsCount(1);
                        bo2Var.setTag(-33024);
                        d87Var = bo2Var;
                    }
                } else {
                    d87Var = new View(viewGroup.getContext());
                }
            } else {
                i82 i82Var = new i82(viewGroup.getContext(), (byte) 12);
                i82Var.setTag(-33024);
                d87Var = i82Var;
            }
        } else {
            d87Var = new View(viewGroup.getContext());
        }
        return new cj9(d87Var);
    }
}
