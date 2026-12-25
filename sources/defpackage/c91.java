package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c91 extends oa {
    public final e91 d;

    public c91(e91 e91Var) {
        this.d = e91Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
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
        return ((d91) this.d.c.get(i)).a;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        String m;
        e91 e91Var = this.d;
        ArrayList arrayList = e91Var.c;
        if (((d91) arrayList.get(i)).a == 2) {
            vuc vucVar = (vuc) vo9Var.a;
            v81 v81Var = ((d91) arrayList.get(i)).c;
            TLObject f2 = e91Var.getMessagesController().f2(v81Var.a);
            boolean z = false;
            String str = null;
            if (f2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) f2;
                if (user.self) {
                    m = uo6.M0(2131745463, null);
                } else {
                    m = h03.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (f2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) f2).title;
            }
            vucVar.setSelfAsSavedMessages(true);
            String f = x81.f(v81Var.b);
            if (i == arrayList.size() - 1 || ((d91) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            vucVar.d(f2, str, f, z);
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        w3c w3cVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        w3c w3cVar2 = new w3c(viewGroup.getContext());
                        w3cVar2.k(uo6.M0(2131747480, null), false);
                        w3cVar2.g(-1, d7c.j7);
                        f8c.h(d7c.X5, null, w3cVar2);
                        w3cVar = w3cVar2;
                    }
                } else {
                    w3cVar = new qua(viewGroup.getContext(), (hd9) null);
                }
            } else {
                View vucVar = new vuc(4, 0, null, viewGroup.getContext(), false, false);
                f8c.h(d7c.X5, null, vucVar);
                view = vucVar;
            }
            return jz6.h(view, view, -1, -2);
        }
        w3c w3cVar3 = new w3c(viewGroup.getContext());
        w3cVar3.o(2131232114, uo6.M0(2131747488, null), true);
        w3cVar3.g(d7c.p6, d7c.o6);
        f8c.h(d7c.X5, null, w3cVar3);
        w3cVar = w3cVar3;
        view = w3cVar;
        return jz6.h(view, view, -1, -2);
    }
}
