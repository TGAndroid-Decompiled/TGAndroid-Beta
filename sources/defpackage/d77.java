package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class d77 extends dg9 {
    public final k77 c;

    public d77(k77 k77Var) {
        this.c = k77Var;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(List list) {
        k77 k77Var = this.c;
        ArrayList arrayList = k77Var.c;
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
            p(!k77Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override
    public final int b() {
        k77 k77Var = this.c;
        int i = 1;
        return ((k77Var.c.isEmpty() || !k77Var.x) ? 0 : 0) + k77Var.c.size() + (!k77Var.B ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        k77 k77Var = this.c;
        if (i == 0 && !k77Var.B) {
            return 2;
        }
        if (i == b() - 1 && !k77Var.c.isEmpty() && k77Var.x) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        k77 k77Var = this.c;
        ArrayList arrayList = k77Var.c;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 == 0) {
            y67 y67Var = (y67) view;
            int i3 = i - (!k77Var.B ? 1 : 0);
            LongSparseArray longSparseArray = k77Var.d;
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
            if (i3 == arrayList.size() - 1 && !k77Var.x) {
                z = false;
            } else {
                z = true;
            }
            wva wvaVar = y67Var.d;
            y67Var.e = tL_chatInviteImporter;
            y67Var.f = z;
            y67Var.setWillNotDraw(!z);
            TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
            ad0 ad0Var = y67Var.a;
            ad0Var.q(user);
            y67Var.b.g(user, ad0Var);
            y67Var.c.l(tlc.r(user), false);
            String s = ii6.s(tL_chatInviteImporter.date, false);
            if (tL_chatInviteImporter.via_chatlist) {
                wvaVar.l(ii6.M0(2131748790, null), false);
                return;
            }
            long j = tL_chatInviteImporter.approved_by;
            if (j == 0) {
                wvaVar.l(ii6.a0("RequestedToJoinAt", null, 2131745800, s), false);
                return;
            }
            TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
            if (user2 != null) {
                wvaVar.l(ii6.a0("AddedBy", null, 2131754354, tlc.k(user2, true), s), false);
            } else {
                wvaVar.l("", false);
            }
        } else if (i2 == 2) {
            view.requestLayout();
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        y67 y67Var;
        k77 k77Var = this.c;
        boolean z = k77Var.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        y67Var = new y67(viewGroup.getContext(), k77Var, z);
                    } else {
                        e eVar = k77Var.g;
                        do2 do2Var = new do2(eVar.getParentActivity(), eVar.getResourceProvider(), (byte) 2);
                        if (k77Var.B) {
                            gzb.h(eyb.X5, eVar.getResourceProvider(), do2Var);
                        }
                        do2Var.e(eyb.X5, eyb.U6, -1);
                        do2Var.setViewType(15);
                        do2Var.setMemberRequestButton(z);
                        do2Var.setIsSingleCell(true);
                        do2Var.setItemsCount(1);
                        do2Var.setTag(-33024);
                        y67Var = do2Var;
                    }
                } else {
                    y67Var = new View(viewGroup.getContext());
                }
            } else {
                n82 n82Var = new n82(viewGroup.getContext(), (byte) 12);
                n82Var.setTag(-33024);
                y67Var = n82Var;
            }
        } else {
            y67Var = new View(viewGroup.getContext());
        }
        return new fh9(y67Var);
    }
}
