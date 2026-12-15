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
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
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
    public final void t(fh9 fh9Var, int i) {
        String m;
        p71 p71Var = this.d;
        ArrayList arrayList = p71Var.c;
        if (((o71) arrayList.get(i)).a == 2) {
            clc clcVar = (clc) fh9Var.a;
            g71 g71Var = ((o71) arrayList.get(i)).c;
            TLObject b2 = p71Var.getMessagesController().b2(g71Var.a);
            boolean z = false;
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    m = ii6.M0(2131745541, null);
                } else {
                    m = by2.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            clcVar.setSelfAsSavedMessages(true);
            String f = i71.f(g71Var.b);
            if (i == arrayList.size() - 1 || ((o71) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            clcVar.d(b2, str, f, z);
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        yub yubVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        yub yubVar2 = new yub(viewGroup.getContext());
                        yubVar2.k(ii6.M0(2131747557, null), false);
                        yubVar2.g(-1, eyb.j7);
                        gzb.h(eyb.X5, null, yubVar2);
                        yubVar = yubVar2;
                    }
                } else {
                    yubVar = new ama(viewGroup.getContext(), (qs9) null);
                }
            } else {
                View clcVar = new clc(4, 0, null, viewGroup.getContext(), false, false);
                gzb.h(eyb.X5, null, clcVar);
                view = clcVar;
            }
            return e37.h(view, view, -1, -2);
        }
        yub yubVar3 = new yub(viewGroup.getContext());
        yubVar3.o(2131232109, ii6.M0(2131747565, null), true);
        yubVar3.g(eyb.p6, eyb.o6);
        gzb.h(eyb.X5, null, yubVar3);
        yubVar = yubVar3;
        view = yubVar;
        return e37.h(view, view, -1, -2);
    }
}
