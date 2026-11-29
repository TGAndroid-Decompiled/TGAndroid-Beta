package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class b71 extends la {
    public final d71 d;

    public b71(d71 d71Var) {
        this.d = d71Var;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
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
        return ((c71) this.d.c.get(i)).a;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        String m;
        d71 d71Var = this.d;
        ArrayList arrayList = d71Var.c;
        if (((c71) arrayList.get(i)).a == 2) {
            xdc xdcVar = (xdc) xa9Var.a;
            u61 u61Var = ((c71) arrayList.get(i)).c;
            TLObject c2 = d71Var.getMessagesController().c2(u61Var.a);
            boolean z = false;
            String str = null;
            if (c2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) c2;
                if (user.self) {
                    m = nd6.M0(2131745597, null);
                } else {
                    m = rw2.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (c2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) c2).title;
            }
            xdcVar.setSelfAsSavedMessages(true);
            String f = w61.f(u61Var.b);
            if (i == arrayList.size() - 1 || ((c71) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            xdcVar.d(c2, str, f, z);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        tnb tnbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        tnb tnbVar2 = new tnb(viewGroup.getContext());
                        tnbVar2.k(nd6.M0(2131747610, null), false);
                        tnbVar2.g(-1, brb.p7);
                        asb.h(brb.d6, null, tnbVar2);
                        tnbVar = tnbVar2;
                    }
                } else {
                    tnbVar = new kfa(viewGroup.getContext(), (mk9) null);
                }
            } else {
                View xdcVar = new xdc(4, 0, null, viewGroup.getContext(), false, false);
                asb.h(brb.d6, null, xdcVar);
                view = xdcVar;
            }
            return ow6.h(view, view, -1, -2);
        }
        tnb tnbVar3 = new tnb(viewGroup.getContext());
        tnbVar3.o(2131232105, nd6.M0(2131747618, null), true);
        tnbVar3.g(brb.v6, brb.u6);
        asb.h(brb.d6, null, tnbVar3);
        tnbVar = tnbVar3;
        view = tnbVar;
        return ow6.h(view, view, -1, -2);
    }
}
