package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k71 extends oa {
    public final m71 d;

    public k71(m71 m71Var) {
        this.d = m71Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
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
    public final void t(cj9 cj9Var, int i) {
        String m;
        m71 m71Var = this.d;
        ArrayList arrayList = m71Var.c;
        if (((l71) arrayList.get(i)).a == 2) {
            wnc wncVar = (wnc) cj9Var.a;
            d71 d71Var = ((l71) arrayList.get(i)).c;
            TLObject d2 = m71Var.getMessagesController().d2(d71Var.a);
            boolean z = false;
            String str = null;
            if (d2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) d2;
                if (user.self) {
                    m = wi6.M0(2131745491, null);
                } else {
                    m = yx2.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (d2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) d2).title;
            }
            wncVar.setSelfAsSavedMessages(true);
            String f = f71.f(d71Var.b);
            if (i == arrayList.size() - 1 || ((l71) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            wncVar.d(d2, str, f, z);
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        gxb gxbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        gxb gxbVar2 = new gxb(viewGroup.getContext());
                        gxbVar2.k(wi6.M0(2131747508, null), false);
                        gxbVar2.g(-1, p0c.j7);
                        r1c.h(p0c.X5, null, gxbVar2);
                        gxbVar = gxbVar2;
                    }
                } else {
                    gxbVar = new aoa(viewGroup.getContext(), (nu9) null);
                }
            } else {
                View wncVar = new wnc(4, 0, null, viewGroup.getContext(), false, false);
                r1c.h(p0c.X5, null, wncVar);
                view = wncVar;
            }
            return j47.h(view, view, -1, -2);
        }
        gxb gxbVar3 = new gxb(viewGroup.getContext());
        gxbVar3.o(2131232113, wi6.M0(2131747516, null), true);
        gxbVar3.g(p0c.p6, p0c.o6);
        r1c.h(p0c.X5, null, gxbVar3);
        gxbVar = gxbVar3;
        view = gxbVar;
        return j47.h(view, view, -1, -2);
    }
}
