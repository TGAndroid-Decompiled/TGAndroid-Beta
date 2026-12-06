package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class f71 extends na {
    public final h71 d;

    public f71(h71 h71Var) {
        this.d = h71Var;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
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
        return ((g71) this.d.c.get(i)).a;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        String m;
        h71 h71Var = this.d;
        ArrayList arrayList = h71Var.c;
        if (((g71) arrayList.get(i)).a == 2) {
            ric ricVar = (ric) ef9Var.a;
            y61 y61Var = ((g71) arrayList.get(i)).c;
            TLObject b2 = h71Var.getMessagesController().b2(y61Var.a);
            boolean z = false;
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    m = fg6.M0(2131745574, null);
                } else {
                    m = nx2.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            ricVar.setSelfAsSavedMessages(true);
            String f = a71.f(y61Var.b);
            if (i == arrayList.size() - 1 || ((g71) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            ricVar.d(b2, str, f, z);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        ksb ksbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        ksb ksbVar2 = new ksb(viewGroup.getContext());
                        ksbVar2.k(fg6.M0(2131747590, null), false);
                        ksbVar2.g(-1, svb.p7);
                        qwb.h(svb.d6, null, ksbVar2);
                        ksbVar = ksbVar2;
                    }
                } else {
                    ksbVar = new xja(viewGroup.getContext(), (to9) null);
                }
            } else {
                View ricVar = new ric(4, 0, null, viewGroup.getContext(), false, false);
                qwb.h(svb.d6, null, ricVar);
                view = ricVar;
            }
            return ez6.h(view, view, -1, -2);
        }
        ksb ksbVar3 = new ksb(viewGroup.getContext());
        ksbVar3.o(2131232107, fg6.M0(2131747598, null), true);
        ksbVar3.g(svb.v6, svb.u6);
        qwb.h(svb.d6, null, ksbVar3);
        ksbVar = ksbVar3;
        view = ksbVar;
        return ez6.h(view, view, -1, -2);
    }
}
