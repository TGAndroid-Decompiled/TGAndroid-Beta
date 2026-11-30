package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c61 extends ka {
    public final e61 d;

    public c61(e61 e61Var) {
        this.d = e61Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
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
        return ((d61) this.d.c.get(i)).a;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        String m;
        e61 e61Var = this.d;
        ArrayList arrayList = e61Var.c;
        if (((d61) arrayList.get(i)).a == 2) {
            mdc mdcVar = (mdc) na9Var.a;
            v51 v51Var = ((d61) arrayList.get(i)).c;
            TLObject b2 = e61Var.getMessagesController().b2(v51Var.a);
            boolean z = false;
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    m = sc6.M0(2131745621, null);
                } else {
                    m = uv2.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            mdcVar.setSelfAsSavedMessages(true);
            String f = x51.f(v51Var.b);
            if (i == arrayList.size() - 1 || ((d61) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            mdcVar.d(b2, str, f, z);
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        hnb hnbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        hnb hnbVar2 = new hnb(viewGroup.getContext());
                        hnbVar2.k(sc6.M0(2131747634, null), false);
                        hnbVar2.g(-1, pqb.p7);
                        nrb.h(pqb.d6, null, hnbVar2);
                        hnbVar = hnbVar2;
                    }
                } else {
                    hnbVar = new efa(viewGroup.getContext(), (ck9) null);
                }
            } else {
                View mdcVar = new mdc(4, 0, null, viewGroup.getContext(), false, false);
                nrb.h(pqb.d6, null, mdcVar);
                view = mdcVar;
            }
            return uv6.h(view, view, -1, -2);
        }
        hnb hnbVar3 = new hnb(viewGroup.getContext());
        hnbVar3.o(2131232107, sc6.M0(2131747642, null), true);
        hnbVar3.g(pqb.v6, pqb.u6);
        nrb.h(pqb.d6, null, hnbVar3);
        hnbVar = hnbVar3;
        view = hnbVar;
        return uv6.h(view, view, -1, -2);
    }
}
