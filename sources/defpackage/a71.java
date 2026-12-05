package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class a71 extends la {
    public final c71 d;

    public a71(c71 c71Var) {
        this.d = c71Var;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i == 1 || i == 2 || i == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final int d(int i) {
        return ((b71) this.d.c.get(i)).a;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        String m;
        c71 c71Var = this.d;
        ArrayList arrayList = c71Var.c;
        if (((b71) arrayList.get(i)).a == 2) {
            kic kicVar = (kic) ue9Var.a;
            t61 t61Var = ((b71) arrayList.get(i)).c;
            TLObject b2 = c71Var.getMessagesController().b2(t61Var.a);
            boolean z = false;
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    m = ag6.M0(2131745573, null);
                } else {
                    m = ix2.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            kicVar.setSelfAsSavedMessages(true);
            String f = v61.f(t61Var.b);
            if (i == arrayList.size() - 1 || ((b71) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            kicVar.d(b2, str, f, z);
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        dsb dsbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        dsb dsbVar2 = new dsb(viewGroup.getContext());
                        dsbVar2.k(ag6.M0(2131747589, null), false);
                        dsbVar2.g(-1, lvb.p7);
                        jwb.h(lvb.d6, null, dsbVar2);
                        dsbVar = dsbVar2;
                    }
                } else {
                    dsbVar = new mja(viewGroup.getContext(), (io9) null);
                }
            } else {
                View kicVar = new kic(4, 0, null, viewGroup.getContext(), false, false);
                jwb.h(lvb.d6, null, kicVar);
                view = kicVar;
            }
            return wx6.h(view, view, -1, -2);
        }
        dsb dsbVar3 = new dsb(viewGroup.getContext());
        dsbVar3.o(2131232107, ag6.M0(2131747597, null), true);
        dsbVar3.g(lvb.v6, lvb.u6);
        jwb.h(lvb.d6, null, dsbVar3);
        dsbVar = dsbVar3;
        view = dsbVar;
        return wx6.h(view, view, -1, -2);
    }
}
