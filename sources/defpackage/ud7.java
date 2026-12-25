package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ud7 extends tn9 {
    public final be7 c;

    public ud7(be7 be7Var) {
        this.c = be7Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(List list) {
        be7 be7Var = this.c;
        ArrayList arrayList = be7Var.c;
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
            p(!be7Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override
    public final int b() {
        be7 be7Var = this.c;
        int i = 1;
        return ((be7Var.c.isEmpty() || !be7Var.x) ? 0 : 0) + be7Var.c.size() + (!be7Var.B ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        be7 be7Var = this.c;
        if (i == 0 && !be7Var.B) {
            return 2;
        }
        if (i == b() - 1 && !be7Var.c.isEmpty() && be7Var.x) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        be7 be7Var = this.c;
        ArrayList arrayList = be7Var.c;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 == 0) {
            od7 od7Var = (od7) view;
            int i3 = i - (!be7Var.B ? 1 : 0);
            LongSparseArray longSparseArray = be7Var.d;
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
            if (i3 == arrayList.size() - 1 && !be7Var.x) {
                z = false;
            } else {
                z = true;
            }
            q4b q4bVar = od7Var.d;
            od7Var.e = tL_chatInviteImporter;
            od7Var.f = z;
            od7Var.setWillNotDraw(!z);
            TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
            le0 le0Var = od7Var.a;
            le0Var.q(user);
            od7Var.b.g(user, le0Var);
            od7Var.c.l(lvc.r(user), false);
            String s = uo6.s(tL_chatInviteImporter.date, false);
            if (tL_chatInviteImporter.via_chatlist) {
                q4bVar.l(uo6.M0(2131748711, null), false);
                return;
            }
            long j = tL_chatInviteImporter.approved_by;
            if (j == 0) {
                q4bVar.l(uo6.a0("RequestedToJoinAt", null, 2131745722, s), false);
                return;
            }
            TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
            if (user2 != null) {
                q4bVar.l(uo6.a0("AddedBy", null, 2131754354, lvc.k(user2, true), s), false);
            } else {
                q4bVar.l("", false);
            }
        } else if (i2 == 2) {
            view.requestLayout();
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        od7 od7Var;
        be7 be7Var = this.c;
        boolean z = be7Var.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        od7Var = new od7(viewGroup.getContext(), be7Var, z);
                    } else {
                        e eVar = be7Var.g;
                        gq2 gq2Var = new gq2(eVar.getParentActivity(), eVar.getResourceProvider(), (byte) 2);
                        if (be7Var.B) {
                            f8c.h(d7c.X5, eVar.getResourceProvider(), gq2Var);
                        }
                        gq2Var.e(d7c.X5, d7c.U6, -1);
                        gq2Var.setViewType(15);
                        gq2Var.setMemberRequestButton(z);
                        gq2Var.setIsSingleCell(true);
                        gq2Var.setItemsCount(1);
                        gq2Var.setTag(-33024);
                        od7Var = gq2Var;
                    }
                } else {
                    od7Var = new View(viewGroup.getContext());
                }
            } else {
                la2 la2Var = new la2(viewGroup.getContext(), (byte) 12);
                la2Var.setTag(-33024);
                od7Var = la2Var;
            }
        } else {
            od7Var = new View(viewGroup.getContext());
        }
        return new vo9(od7Var);
    }
}
