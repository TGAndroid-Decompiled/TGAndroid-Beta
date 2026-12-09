package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k71 extends oa {
    public final m71 d;

    public k71(m71 m71Var) {
        this.d = m71Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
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
        return ((l71) this.d.c.get(i)).a;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        String m;
        m71 m71Var = this.d;
        ArrayList arrayList = m71Var.c;
        if (((l71) arrayList.get(i)).a == 2) {
            kjc kjcVar = (kjc) ig9Var.a;
            d71 d71Var = ((l71) arrayList.get(i)).c;
            TLObject b2 = m71Var.getMessagesController().b2(d71Var.a);
            boolean z = false;
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    m = kh6.M0(2131745565, null);
                } else {
                    m = sx2.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            kjcVar.setSelfAsSavedMessages(true);
            String f = f71.f(d71Var.b);
            if (i == arrayList.size() - 1 || ((l71) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            kjcVar.d(b2, str, f, z);
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        gtb gtbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        gtb gtbVar2 = new gtb(viewGroup.getContext());
                        gtbVar2.k(kh6.M0(2131747581, null), false);
                        gtbVar2.g(-1, nwb.p7);
                        lxb.h(nwb.d6, null, gtbVar2);
                        gtbVar = gtbVar2;
                    }
                } else {
                    gtbVar = new ska(viewGroup.getContext(), (op9) null);
                }
            } else {
                View kjcVar = new kjc(4, 0, null, viewGroup.getContext(), false, false);
                lxb.h(nwb.d6, null, kjcVar);
                view = kjcVar;
            }
            return j07.h(view, view, -1, -2);
        }
        gtb gtbVar3 = new gtb(viewGroup.getContext());
        gtbVar3.o(2131232109, kh6.M0(2131747589, null), true);
        gtbVar3.g(nwb.v6, nwb.u6);
        lxb.h(nwb.d6, null, gtbVar3);
        gtbVar = gtbVar3;
        view = gtbVar;
        return j07.h(view, view, -1, -2);
    }
}
