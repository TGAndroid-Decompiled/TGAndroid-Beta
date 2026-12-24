package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e91 extends oa {
    public final g91 d;

    public e91(g91 g91Var) {
        this.d = g91Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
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
        return ((f91) this.d.c.get(i)).a;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        String m;
        g91 g91Var = this.d;
        ArrayList arrayList = g91Var.c;
        if (((f91) arrayList.get(i)).a == 2) {
            ewc ewcVar = (ewc) vp9Var.a;
            x81 x81Var = ((f91) arrayList.get(i)).c;
            TLObject e2 = g91Var.getMessagesController().e2(x81Var.a);
            boolean z = false;
            String str = null;
            if (e2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) e2;
                if (user.self) {
                    m = xo6.M0(2131745460, null);
                } else {
                    m = j03.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (e2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) e2).title;
            }
            ewcVar.setSelfAsSavedMessages(true);
            String f = z81.f(x81Var.b);
            if (i == arrayList.size() - 1 || ((f91) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            ewcVar.d(e2, str, f, z);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        c5c c5cVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        c5c c5cVar2 = new c5c(viewGroup.getContext());
                        c5cVar2.k(xo6.M0(2131747477, null), false);
                        c5cVar2.g(-1, l8c.j7);
                        n9c.h(l8c.X5, null, c5cVar2);
                        c5cVar = c5cVar2;
                    }
                } else {
                    c5cVar = new qva(viewGroup.getContext(), (dg9) null);
                }
            } else {
                View ewcVar = new ewc(4, 0, null, viewGroup.getContext(), false, false);
                n9c.h(l8c.X5, null, ewcVar);
                view = ewcVar;
            }
            return yz6.g(view, view, -1, -2);
        }
        c5c c5cVar3 = new c5c(viewGroup.getContext());
        c5cVar3.o(2131232114, xo6.M0(2131747485, null), true);
        c5cVar3.g(l8c.p6, l8c.o6);
        n9c.h(l8c.X5, null, c5cVar3);
        c5cVar = c5cVar3;
        view = c5cVar;
        return yz6.g(view, view, -1, -2);
    }
}
