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
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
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
    public final void t(bh9 bh9Var, int i) {
        String m;
        p71 p71Var = this.d;
        ArrayList arrayList = p71Var.c;
        if (((o71) arrayList.get(i)).a == 2) {
            tkc tkcVar = (tkc) bh9Var.a;
            g71 g71Var = ((o71) arrayList.get(i)).c;
            TLObject b2 = p71Var.getMessagesController().b2(g71Var.a);
            boolean z = false;
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    m = fi6.M0(2131745541, null);
                } else {
                    m = by2.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            tkcVar.setSelfAsSavedMessages(true);
            String f = i71.f(g71Var.b);
            if (i == arrayList.size() - 1 || ((o71) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            tkcVar.d(b2, str, f, z);
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        pub pubVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        pub pubVar2 = new pub(viewGroup.getContext());
                        pubVar2.k(fi6.M0(2131747557, null), false);
                        pubVar2.g(-1, vxb.j7);
                        xyb.h(vxb.X5, null, pubVar2);
                        pubVar = pubVar2;
                    }
                } else {
                    pubVar = new wla(viewGroup.getContext(), (ms9) null);
                }
            } else {
                View tkcVar = new tkc(4, 0, null, viewGroup.getContext(), false, false);
                xyb.h(vxb.X5, null, tkcVar);
                view = tkcVar;
            }
            return a37.h(view, view, -1, -2);
        }
        pub pubVar3 = new pub(viewGroup.getContext());
        pubVar3.o(2131232109, fi6.M0(2131747565, null), true);
        pubVar3.g(vxb.p6, vxb.o6);
        xyb.h(vxb.X5, null, pubVar3);
        pubVar = pubVar3;
        view = pubVar;
        return a37.h(view, view, -1, -2);
    }
}
