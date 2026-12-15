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
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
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
    public final void t(hh9 hh9Var, int i) {
        String m;
        p71 p71Var = this.d;
        ArrayList arrayList = p71Var.c;
        if (((o71) arrayList.get(i)).a == 2) {
            elc elcVar = (elc) hh9Var.a;
            g71 g71Var = ((o71) arrayList.get(i)).c;
            TLObject b2 = p71Var.getMessagesController().b2(g71Var.a);
            boolean z = false;
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    m = ki6.M0(2131745541, null);
                } else {
                    m = by2.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            elcVar.setSelfAsSavedMessages(true);
            String f = i71.f(g71Var.b);
            if (i == arrayList.size() - 1 || ((o71) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            elcVar.d(b2, str, f, z);
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        avb avbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        avb avbVar2 = new avb(viewGroup.getContext());
                        avbVar2.k(ki6.M0(2131747557, null), false);
                        avbVar2.g(-1, gyb.j7);
                        izb.h(gyb.X5, null, avbVar2);
                        avbVar = avbVar2;
                    }
                } else {
                    avbVar = new cma(viewGroup.getContext(), (ss9) null);
                }
            } else {
                View elcVar = new elc(4, 0, null, viewGroup.getContext(), false, false);
                izb.h(gyb.X5, null, elcVar);
                view = elcVar;
            }
            return g37.h(view, view, -1, -2);
        }
        avb avbVar3 = new avb(viewGroup.getContext());
        avbVar3.o(2131232109, ki6.M0(2131747565, null), true);
        avbVar3.g(gyb.p6, gyb.o6);
        izb.h(gyb.X5, null, avbVar3);
        avbVar = avbVar3;
        view = avbVar;
        return g37.h(view, view, -1, -2);
    }
}
