package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n61 extends ka {
    public final p61 d;

    public n61(p61 p61Var) {
        this.d = p61Var;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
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
        return ((o61) this.d.c.get(i)).a;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        String m;
        p61 p61Var = this.d;
        ArrayList arrayList = p61Var.c;
        if (((o61) arrayList.get(i)).a == 2) {
            vfc vfcVar = (vfc) vc9Var.a;
            g61 g61Var = ((o61) arrayList.get(i)).c;
            TLObject b2 = p61Var.getMessagesController().b2(g61Var.a);
            boolean z = false;
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    m = ue6.M0(2131745621, null);
                } else {
                    m = pw2.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            vfcVar.setSelfAsSavedMessages(true);
            String f = i61.f(g61Var.b);
            if (i == arrayList.size() - 1 || ((o61) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            vfcVar.d(b2, str, f, z);
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        spb spbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        spb spbVar2 = new spb(viewGroup.getContext());
                        spbVar2.k(ue6.M0(2131747634, null), false);
                        spbVar2.g(-1, zsb.p7);
                        xtb.h(zsb.d6, null, spbVar2);
                        spbVar = spbVar2;
                    }
                } else {
                    spbVar = new lha(viewGroup.getContext(), (jm9) null);
                }
            } else {
                View vfcVar = new vfc(4, 0, null, viewGroup.getContext(), false, false);
                xtb.h(zsb.d6, null, vfcVar);
                view = vfcVar;
            }
            return rw6.h(view, view, -1, -2);
        }
        spb spbVar3 = new spb(viewGroup.getContext());
        spbVar3.o(2131232107, ue6.M0(2131747642, null), true);
        spbVar3.g(zsb.v6, zsb.u6);
        xtb.h(zsb.d6, null, spbVar3);
        spbVar = spbVar3;
        view = spbVar;
        return rw6.h(view, view, -1, -2);
    }
}
