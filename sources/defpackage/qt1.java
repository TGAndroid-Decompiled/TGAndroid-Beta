package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class qt1 extends ma7 {
    public final gw1 I;

    public qt1(gw1 gw1Var, Context context, gw1 gw1Var2, nm0 nm0Var, o97 o97Var, TLRPC.User user, TLRPC.Chat chat, int i, ia7 ia7Var, int i2, boolean z) {
        super(context, gw1Var2, nm0Var, o97Var, user, chat, i, ia7Var, i2, z);
        this.I = gw1Var;
    }

    @Override
    public final void b() {
        k97 k97Var;
        vv1 vv1Var;
        gw1 gw1Var = this.I;
        vv1 vv1Var2 = gw1Var.D5;
        if (vv1Var2 != null && (k97Var = vv1Var2.a) != null && ((vv1Var = gw1Var.x5.d) == null || vv1Var.a == null || k97Var.f1() == gw1Var.x5.d.a.f1())) {
            return;
        }
        gw1Var.D5 = gw1Var.x5.d;
    }

    @Override
    public final void c(boolean z) {
        int i;
        boolean z2;
        boolean z3;
        m97 m97Var;
        int i2 = 0;
        a(false);
        gw1 gw1Var = this.I;
        o97 o97Var = gw1Var.x5;
        if (o97Var != null) {
            if (!z) {
                gw1Var.E5 = true;
            }
            m97 m97Var2 = o97Var.b;
            if (m97Var2 != null) {
                int size = m97Var2.e.size();
                i = 0;
                z2 = false;
                for (int i3 = 0; i3 < size; i3++) {
                    k97 k97Var = (k97) gw1Var.x5.b.e.get(i3);
                    if (k97Var.D4()) {
                        i = 3;
                    } else if (k97Var.T3()) {
                        if (i != 2) {
                            if (k97Var.Z3()) {
                                i = 2;
                            } else {
                                i = 1;
                            }
                        }
                    } else if (k97Var.A3()) {
                        z2 = true;
                    }
                    gw1Var.o6[0].put(k97Var.f1(), k97Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = xg4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            if (!z && (m97Var = gw1Var.x5.a) != null && !m97Var.e.isEmpty() && gw1Var.x5.d == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            j.putBoolean("reply_to", z3);
            if (z3) {
                gw1Var.Wa(j, (k97) gw1Var.x5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            m97 m97Var3 = gw1Var.x5.b;
            if (m97Var3 != null) {
                i2 = m97Var3.e.size();
            }
            j.putInt("messagesCount", i2);
            j.putBoolean("canSelectTopics", true);
            xl3 xl3Var = new xl3(j);
            xl3Var.E2 = gw1Var;
            gw1Var.presentFragment(xl3Var);
        }
    }
}
