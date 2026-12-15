package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n71 extends oa {
    public final p71 d;

    public n71(p71 p71Var) {
        this.d = p71Var;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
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
        return ((o71) this.d.c.get(i)).a;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        String m;
        p71 p71Var = this.d;
        ArrayList arrayList = p71Var.c;
        if (((o71) arrayList.get(i)).a == 2) {
            alc alcVar = (alc) eh9Var.a;
            g71 g71Var = ((o71) arrayList.get(i)).c;
            TLObject b2 = p71Var.getMessagesController().b2(g71Var.a);
            boolean z = false;
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    m = hi6.M0(2131745541, null);
                } else {
                    m = by2.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            alcVar.setSelfAsSavedMessages(true);
            String f = i71.f(g71Var.b);
            if (i == arrayList.size() - 1 || ((o71) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            alcVar.d(b2, str, f, z);
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        wub wubVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        wub wubVar2 = new wub(viewGroup.getContext());
                        wubVar2.k(hi6.M0(2131747557, null), false);
                        wubVar2.g(-1, cyb.j7);
                        ezb.h(cyb.X5, null, wubVar2);
                        wubVar = wubVar2;
                    }
                } else {
                    wubVar = new zla(viewGroup.getContext(), (ps9) null);
                }
            } else {
                View alcVar = new alc(4, 0, null, viewGroup.getContext(), false, false);
                ezb.h(cyb.X5, null, alcVar);
                view = alcVar;
            }
            return d37.h(view, view, -1, -2);
        }
        wub wubVar3 = new wub(viewGroup.getContext());
        wubVar3.o(2131232109, hi6.M0(2131747565, null), true);
        wubVar3.g(cyb.p6, cyb.o6);
        ezb.h(cyb.X5, null, wubVar3);
        wubVar = wubVar3;
        view = wubVar;
        return d37.h(view, view, -1, -2);
    }
}
