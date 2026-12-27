package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class be7 extends no9 {
    public final ie7 c;

    public be7(ie7 ie7Var) {
        this.c = ie7Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(List list) {
        ie7 ie7Var = this.c;
        ArrayList arrayList = ie7Var.c;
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
            p(!ie7Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override
    public final int b() {
        ie7 ie7Var = this.c;
        int i = 1;
        return ((ie7Var.c.isEmpty() || !ie7Var.x) ? 0 : 0) + ie7Var.c.size() + (!ie7Var.B ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        ie7 ie7Var = this.c;
        if (i == 0 && !ie7Var.B) {
            return 2;
        }
        if (i == b() - 1 && !ie7Var.c.isEmpty() && ie7Var.x) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        ie7 ie7Var = this.c;
        ArrayList arrayList = ie7Var.c;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 == 0) {
            vd7 vd7Var = (vd7) view;
            int i3 = i - (!ie7Var.B ? 1 : 0);
            LongSparseArray longSparseArray = ie7Var.d;
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
            if (i3 == arrayList.size() - 1 && !ie7Var.x) {
                z = false;
            } else {
                z = true;
            }
            i5b i5bVar = vd7Var.d;
            vd7Var.e = tL_chatInviteImporter;
            vd7Var.f = z;
            vd7Var.setWillNotDraw(!z);
            TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
            je0 je0Var = vd7Var.a;
            je0Var.q(user);
            vd7Var.b.g(user, je0Var);
            vd7Var.c.l(zfe.r(user), false);
            String s = qo6.s(tL_chatInviteImporter.date, false);
            if (tL_chatInviteImporter.via_chatlist) {
                i5bVar.l(qo6.M0(2131748711, null), false);
                return;
            }
            long j = tL_chatInviteImporter.approved_by;
            if (j == 0) {
                i5bVar.l(qo6.a0("RequestedToJoinAt", null, 2131745722, s), false);
                return;
            }
            TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
            if (user2 != null) {
                i5bVar.l(qo6.a0("AddedBy", null, 2131754354, zfe.k(user2, true), s), false);
            } else {
                i5bVar.l("", false);
            }
        } else if (i2 == 2) {
            view.requestLayout();
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        vd7 vd7Var;
        ie7 ie7Var = this.c;
        boolean z = ie7Var.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        vd7Var = new vd7(viewGroup.getContext(), ie7Var, z);
                    } else {
                        e eVar = ie7Var.g;
                        aq2 aq2Var = new aq2(eVar.getParentActivity(), eVar.getResourceProvider(), (byte) 2);
                        if (ie7Var.B) {
                            qsd.h(ord.X5, eVar.getResourceProvider(), aq2Var);
                        }
                        aq2Var.e(ord.X5, ord.U6, -1);
                        aq2Var.setViewType(15);
                        aq2Var.setMemberRequestButton(z);
                        aq2Var.setIsSingleCell(true);
                        aq2Var.setItemsCount(1);
                        aq2Var.setTag(-33024);
                        vd7Var = aq2Var;
                    }
                } else {
                    vd7Var = new View(viewGroup.getContext());
                }
            } else {
                ga2 ga2Var = new ga2(viewGroup.getContext(), (byte) 12);
                ga2Var.setTag(-33024);
                vd7Var = ga2Var;
            }
        } else {
            vd7Var = new View(viewGroup.getContext());
        }
        return new pp9(vd7Var);
    }
}
