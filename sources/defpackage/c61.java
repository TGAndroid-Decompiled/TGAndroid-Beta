package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c61 extends la {
    public final e61 d;

    public c61(e61 e61Var) {
        this.d = e61Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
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
    public final void t(ub9 ub9Var, int i) {
        String m;
        e61 e61Var = this.d;
        ArrayList arrayList = e61Var.c;
        if (((d61) arrayList.get(i)).a == 2) {
            tec tecVar = (tec) ub9Var.a;
            v51 v51Var = ((d61) arrayList.get(i)).c;
            TLObject b2 = e61Var.getMessagesController().b2(v51Var.a);
            boolean z = false;
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    m = xd6.M0(2131745621, null);
                } else {
                    m = wv2.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            tecVar.setSelfAsSavedMessages(true);
            String f = x51.f(v51Var.b);
            if (i == arrayList.size() - 1 || ((d61) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            tecVar.d(b2, str, f, z);
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        pob pobVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        pob pobVar2 = new pob(viewGroup.getContext());
                        pobVar2.k(xd6.M0(2131747634, null), false);
                        pobVar2.g(-1, xrb.p7);
                        vsb.h(xrb.d6, null, pobVar2);
                        pobVar = pobVar2;
                    }
                } else {
                    pobVar = new kga(viewGroup.getContext(), (jl9) null);
                }
            } else {
                View tecVar = new tec(4, 0, null, viewGroup.getContext(), false, false);
                vsb.h(xrb.d6, null, tecVar);
                view = tecVar;
            }
            return uv6.h(view, view, -1, -2);
        }
        pob pobVar3 = new pob(viewGroup.getContext());
        pobVar3.o(2131232107, xd6.M0(2131747642, null), true);
        pobVar3.g(xrb.v6, xrb.u6);
        vsb.h(xrb.d6, null, pobVar3);
        pobVar = pobVar3;
        view = pobVar;
        return uv6.h(view, view, -1, -2);
    }
}
