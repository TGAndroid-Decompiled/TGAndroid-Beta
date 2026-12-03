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
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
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
    public final void t(pd9 pd9Var, int i) {
        String m;
        c71 c71Var = this.d;
        ArrayList arrayList = c71Var.c;
        if (((b71) arrayList.get(i)).a == 2) {
            vgc vgcVar = (vgc) pd9Var.a;
            t61 t61Var = ((b71) arrayList.get(i)).c;
            TLObject b2 = c71Var.getMessagesController().b2(t61Var.a);
            boolean z = false;
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    m = qf6.M0(2131745614, null);
                } else {
                    m = jx2.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            vgcVar.setSelfAsSavedMessages(true);
            String f = v61.f(t61Var.b);
            if (i == arrayList.size() - 1 || ((b71) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            vgcVar.d(b2, str, f, z);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        qqb qqbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        qqb qqbVar2 = new qqb(viewGroup.getContext());
                        qqbVar2.k(qf6.M0(2131747629, null), false);
                        qqbVar2.g(-1, wtb.p7);
                        uub.h(wtb.d6, null, qqbVar2);
                        qqbVar = qqbVar2;
                    }
                } else {
                    qqbVar = new fia(viewGroup.getContext(), (ep9) null);
                }
            } else {
                View vgcVar = new vgc(4, 0, null, viewGroup.getContext(), false, false);
                uub.h(wtb.d6, null, vgcVar);
                view = vgcVar;
            }
            return x07.h(view, view, -1, -2);
        }
        qqb qqbVar3 = new qqb(viewGroup.getContext());
        qqbVar3.o(2131232107, qf6.M0(2131747637, null), true);
        qqbVar3.g(wtb.v6, wtb.u6);
        uub.h(wtb.d6, null, qqbVar3);
        qqbVar = qqbVar3;
        view = qqbVar;
        return x07.h(view, view, -1, -2);
    }
}
