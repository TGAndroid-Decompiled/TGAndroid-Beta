package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k71 extends na {
    public final m71 d;

    public k71(m71 m71Var) {
        this.d = m71Var;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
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
        return ((l71) this.d.c.get(i)).a;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        String m;
        m71 m71Var = this.d;
        ArrayList arrayList = m71Var.c;
        if (((l71) arrayList.get(i)).a == 2) {
            ajc ajcVar = (ajc) zf9Var.a;
            d71 d71Var = ((l71) arrayList.get(i)).c;
            TLObject b2 = m71Var.getMessagesController().b2(d71Var.a);
            boolean z = false;
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    m = jh6.M0(2131745557, null);
                } else {
                    m = px2.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            ajcVar.setSelfAsSavedMessages(true);
            String f = f71.f(d71Var.b);
            if (i == arrayList.size() - 1 || ((l71) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            ajcVar.d(b2, str, f, z);
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        btb btbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        btb btbVar2 = new btb(viewGroup.getContext());
                        btbVar2.k(jh6.M0(2131747573, null), false);
                        btbVar2.g(-1, jwb.p7);
                        hxb.h(jwb.d6, null, btbVar2);
                        btbVar = btbVar2;
                    }
                } else {
                    btbVar = new mka(viewGroup.getContext(), (gp9) null);
                }
            } else {
                View ajcVar = new ajc(4, 0, null, viewGroup.getContext(), false, false);
                hxb.h(jwb.d6, null, ajcVar);
                view = ajcVar;
            }
            return xz6.h(view, view, -1, -2);
        }
        btb btbVar3 = new btb(viewGroup.getContext());
        btbVar3.o(2131232109, jh6.M0(2131747581, null), true);
        btbVar3.g(jwb.v6, jwb.u6);
        hxb.h(jwb.d6, null, btbVar3);
        btbVar = btbVar3;
        view = btbVar;
        return xz6.h(view, view, -1, -2);
    }
}
