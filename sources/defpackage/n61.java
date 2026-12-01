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
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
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
    public final void t(zc9 zc9Var, int i) {
        String m;
        p61 p61Var = this.d;
        ArrayList arrayList = p61Var.c;
        if (((o61) arrayList.get(i)).a == 2) {
            agc agcVar = (agc) zc9Var.a;
            g61 g61Var = ((o61) arrayList.get(i)).c;
            TLObject b2 = p61Var.getMessagesController().b2(g61Var.a);
            boolean z = false;
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    m = ue6.M0(2131745619, null);
                } else {
                    m = pw2.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            agcVar.setSelfAsSavedMessages(true);
            String f = i61.f(g61Var.b);
            if (i == arrayList.size() - 1 || ((o61) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            agcVar.d(b2, str, f, z);
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        xpb xpbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        xpb xpbVar2 = new xpb(viewGroup.getContext());
                        xpbVar2.k(ue6.M0(2131747632, null), false);
                        xpbVar2.g(-1, etb.p7);
                        cub.h(etb.d6, null, xpbVar2);
                        xpbVar = xpbVar2;
                    }
                } else {
                    xpbVar = new pha(viewGroup.getContext(), (nm9) null);
                }
            } else {
                View agcVar = new agc(4, 0, null, viewGroup.getContext(), false, false);
                cub.h(etb.d6, null, agcVar);
                view = agcVar;
            }
            return rw6.h(view, view, -1, -2);
        }
        xpb xpbVar3 = new xpb(viewGroup.getContext());
        xpbVar3.o(2131232107, ue6.M0(2131747640, null), true);
        xpbVar3.g(etb.v6, etb.u6);
        cub.h(etb.d6, null, xpbVar3);
        xpbVar = xpbVar3;
        view = xpbVar;
        return rw6.h(view, view, -1, -2);
    }
}
