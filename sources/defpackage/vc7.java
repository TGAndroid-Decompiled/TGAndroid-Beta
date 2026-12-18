package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vc7 extends an9 {
    public final cd7 c;

    public vc7(cd7 cd7Var) {
        this.c = cd7Var;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(List list) {
        cd7 cd7Var = this.c;
        ArrayList arrayList = cd7Var.c;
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
            p(!cd7Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override
    public final int b() {
        cd7 cd7Var = this.c;
        int i = 1;
        return ((cd7Var.c.isEmpty() || !cd7Var.x) ? 0 : 0) + cd7Var.c.size() + (!cd7Var.B ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        cd7 cd7Var = this.c;
        if (i == 0 && !cd7Var.B) {
            return 2;
        }
        if (i == b() - 1 && !cd7Var.c.isEmpty() && cd7Var.x) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        boolean z;
        cd7 cd7Var = this.c;
        ArrayList arrayList = cd7Var.c;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 == 0) {
            qc7 qc7Var = (qc7) view;
            int i3 = i - (!cd7Var.B ? 1 : 0);
            LongSparseArray longSparseArray = cd7Var.d;
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
            if (i3 == arrayList.size() - 1 && !cd7Var.x) {
                z = false;
            } else {
                z = true;
            }
            t3b t3bVar = qc7Var.d;
            qc7Var.e = tL_chatInviteImporter;
            qc7Var.f = z;
            qc7Var.setWillNotDraw(!z);
            TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
            ld0 ld0Var = qc7Var.a;
            ld0Var.q(user);
            qc7Var.b.g(user, ld0Var);
            qc7Var.c.l(muc.r(user), false);
            String s = on6.s(tL_chatInviteImporter.date, false);
            if (tL_chatInviteImporter.via_chatlist) {
                t3bVar.l(on6.M0(2131748754, null), false);
                return;
            }
            long j = tL_chatInviteImporter.approved_by;
            if (j == 0) {
                t3bVar.l(on6.a0("RequestedToJoinAt", null, 2131745764, s), false);
                return;
            }
            TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
            if (user2 != null) {
                t3bVar.l(on6.a0("AddedBy", null, 2131754354, muc.k(user2, true), s), false);
            } else {
                t3bVar.l("", false);
            }
        } else if (i2 == 2) {
            view.requestLayout();
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        qc7 qc7Var;
        cd7 cd7Var = this.c;
        boolean z = cd7Var.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        qc7Var = new qc7(viewGroup.getContext(), cd7Var, z);
                    } else {
                        e eVar = cd7Var.g;
                        gp2 gp2Var = new gp2(eVar.getParentActivity(), eVar.getResourceProvider(), (byte) 2);
                        if (cd7Var.B) {
                            m7c.h(j6c.X5, eVar.getResourceProvider(), gp2Var);
                        }
                        gp2Var.e(j6c.X5, j6c.U6, -1);
                        gp2Var.setViewType(15);
                        gp2Var.setMemberRequestButton(z);
                        gp2Var.setIsSingleCell(true);
                        gp2Var.setItemsCount(1);
                        gp2Var.setTag(-33024);
                        qc7Var = gp2Var;
                    }
                } else {
                    qc7Var = new View(viewGroup.getContext());
                }
            } else {
                q92 q92Var = new q92(viewGroup.getContext(), (byte) 12);
                q92Var.setTag(-33024);
                qc7Var = q92Var;
            }
        } else {
            qc7Var = new View(viewGroup.getContext());
        }
        return new co9(qc7Var);
    }
}
