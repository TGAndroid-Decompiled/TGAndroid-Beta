package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class m57 extends be9 {
    public final t57 c;

    public m57(t57 t57Var) {
        this.c = t57Var;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(List list) {
        t57 t57Var = this.c;
        ArrayList arrayList = t57Var.c;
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
            p(!t57Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override
    public final int b() {
        t57 t57Var = this.c;
        int i = 1;
        return ((t57Var.c.isEmpty() || !t57Var.x) ? 0 : 0) + t57Var.c.size() + (!t57Var.B ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        t57 t57Var = this.c;
        if (i == 0 && !t57Var.B) {
            return 2;
        }
        if (i == b() - 1 && !t57Var.c.isEmpty() && t57Var.x) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        t57 t57Var = this.c;
        ArrayList arrayList = t57Var.c;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 == 0) {
            h57 h57Var = (h57) view;
            int i3 = i - (!t57Var.B ? 1 : 0);
            LongSparseArray longSparseArray = t57Var.d;
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
            if (i3 == arrayList.size() - 1 && !t57Var.x) {
                z = false;
            } else {
                z = true;
            }
            tta ttaVar = h57Var.d;
            h57Var.e = tL_chatInviteImporter;
            h57Var.f = z;
            h57Var.setWillNotDraw(!z);
            TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
            uc0 uc0Var = h57Var.a;
            uc0Var.q(user);
            h57Var.b.g(user, uc0Var);
            h57Var.c.l(ijc.r(user), false);
            String s = fg6.s(tL_chatInviteImporter.date, false);
            if (tL_chatInviteImporter.via_chatlist) {
                ttaVar.l(fg6.M0(2131748816, null), false);
                return;
            }
            long j = tL_chatInviteImporter.approved_by;
            if (j == 0) {
                ttaVar.l(fg6.a0("RequestedToJoinAt", null, 2131745833, s), false);
                return;
            }
            TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
            if (user2 != null) {
                ttaVar.l(fg6.a0("AddedBy", null, 2131754354, ijc.k(user2, true), s), false);
            } else {
                ttaVar.l("", false);
            }
        } else if (i2 == 2) {
            view.requestLayout();
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        h57 h57Var;
        t57 t57Var = this.c;
        boolean z = t57Var.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        h57Var = new h57(viewGroup.getContext(), t57Var, z);
                    } else {
                        e eVar = t57Var.g;
                        mn2 mn2Var = new mn2(eVar.getParentActivity(), eVar.getResourceProvider(), (byte) 2);
                        if (t57Var.B) {
                            qwb.h(svb.d6, eVar.getResourceProvider(), mn2Var);
                        }
                        mn2Var.e(svb.d6, svb.a7, -1);
                        mn2Var.setViewType(15);
                        mn2Var.setMemberRequestButton(z);
                        mn2Var.setIsSingleCell(true);
                        mn2Var.setItemsCount(1);
                        mn2Var.setTag(-33024);
                        h57Var = mn2Var;
                    }
                } else {
                    h57Var = new View(viewGroup.getContext());
                }
            } else {
                m82 m82Var = new m82(viewGroup.getContext(), (byte) 12);
                m82Var.setTag(-33024);
                h57Var = m82Var;
            }
        } else {
            h57Var = new View(viewGroup.getContext());
        }
        return new ef9(h57Var);
    }
}
