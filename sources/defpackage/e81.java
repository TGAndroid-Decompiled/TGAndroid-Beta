package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e81 extends oa {
    public final g81 d;

    public e81(g81 g81Var) {
        this.d = g81Var;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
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
        return ((f81) this.d.c.get(i)).a;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        String m;
        g81 g81Var = this.d;
        ArrayList arrayList = g81Var.c;
        if (((f81) arrayList.get(i)).a == 2) {
            wtc wtcVar = (wtc) co9Var.a;
            x71 x71Var = ((f81) arrayList.get(i)).c;
            TLObject b2 = g81Var.getMessagesController().b2(x71Var.a);
            boolean z = false;
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    m = on6.M0(2131745505, null);
                } else {
                    m = gz2.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            wtcVar.setSelfAsSavedMessages(true);
            String f = z71.f(x71Var.b);
            if (i == arrayList.size() - 1 || ((f81) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            wtcVar.d(b2, str, f, z);
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        b3c b3cVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        b3c b3cVar2 = new b3c(viewGroup.getContext());
                        b3cVar2.k(on6.M0(2131747521, null), false);
                        b3cVar2.g(-1, j6c.j7);
                        m7c.h(j6c.X5, null, b3cVar2);
                        b3cVar = b3cVar2;
                    }
                } else {
                    b3cVar = new aua(viewGroup.getContext(), (le9) null);
                }
            } else {
                View wtcVar = new wtc(4, 0, null, viewGroup.getContext(), false, false);
                m7c.h(j6c.X5, null, wtcVar);
                view = wtcVar;
            }
            return ny6.g(view, view, -1, -2);
        }
        b3c b3cVar3 = new b3c(viewGroup.getContext());
        b3cVar3.o(2131232113, on6.M0(2131747529, null), true);
        b3cVar3.g(j6c.p6, j6c.o6);
        m7c.h(j6c.X5, null, b3cVar3);
        b3cVar = b3cVar3;
        view = b3cVar;
        return ny6.g(view, view, -1, -2);
    }
}
