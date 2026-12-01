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
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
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
    public final void t(yc9 yc9Var, int i) {
        String m;
        p61 p61Var = this.d;
        ArrayList arrayList = p61Var.c;
        if (((o61) arrayList.get(i)).a == 2) {
            yfc yfcVar = (yfc) yc9Var.a;
            g61 g61Var = ((o61) arrayList.get(i)).c;
            TLObject b2 = p61Var.getMessagesController().b2(g61Var.a);
            boolean z = false;
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    m = ve6.M0(2131745621, null);
                } else {
                    m = pw2.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            yfcVar.setSelfAsSavedMessages(true);
            String f = i61.f(g61Var.b);
            if (i == arrayList.size() - 1 || ((o61) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            yfcVar.d(b2, str, f, z);
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        vpb vpbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        vpb vpbVar2 = new vpb(viewGroup.getContext());
                        vpbVar2.k(ve6.M0(2131747634, null), false);
                        vpbVar2.g(-1, ctb.p7);
                        aub.h(ctb.d6, null, vpbVar2);
                        vpbVar = vpbVar2;
                    }
                } else {
                    vpbVar = new oha(viewGroup.getContext(), (mm9) null);
                }
            } else {
                View yfcVar = new yfc(4, 0, null, viewGroup.getContext(), false, false);
                aub.h(ctb.d6, null, yfcVar);
                view = yfcVar;
            }
            return sw6.h(view, view, -1, -2);
        }
        vpb vpbVar3 = new vpb(viewGroup.getContext());
        vpbVar3.o(2131232107, ve6.M0(2131747642, null), true);
        vpbVar3.g(ctb.v6, ctb.u6);
        aub.h(ctb.d6, null, vpbVar3);
        vpbVar = vpbVar3;
        view = vpbVar;
        return sw6.h(view, view, -1, -2);
    }
}
