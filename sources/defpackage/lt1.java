package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class lt1 extends ga7 {
    public final bw1 I;

    public lt1(bw1 bw1Var, Context context, bw1 bw1Var2, jm0 jm0Var, i97 i97Var, TLRPC.User user, TLRPC.Chat chat, int i, ca7 ca7Var, int i2, boolean z) {
        super(context, bw1Var2, jm0Var, i97Var, user, chat, i, ca7Var, i2, z);
        this.I = bw1Var;
    }

    @Override
    public final void b() {
        e97 e97Var;
        qv1 qv1Var;
        bw1 bw1Var = this.I;
        qv1 qv1Var2 = bw1Var.D5;
        if (qv1Var2 != null && (e97Var = qv1Var2.a) != null && ((qv1Var = bw1Var.x5.d) == null || qv1Var.a == null || e97Var.f1() == bw1Var.x5.d.a.f1())) {
            return;
        }
        bw1Var.D5 = bw1Var.x5.d;
    }

    @Override
    public final void c(boolean z) {
        int i;
        boolean z2;
        boolean z3;
        g97 g97Var;
        int i2 = 0;
        a(false);
        bw1 bw1Var = this.I;
        i97 i97Var = bw1Var.x5;
        if (i97Var != null) {
            if (!z) {
                bw1Var.E5 = true;
            }
            g97 g97Var2 = i97Var.b;
            if (g97Var2 != null) {
                int size = g97Var2.e.size();
                i = 0;
                z2 = false;
                for (int i3 = 0; i3 < size; i3++) {
                    e97 e97Var = (e97) bw1Var.x5.b.e.get(i3);
                    if (e97Var.D4()) {
                        i = 3;
                    } else if (e97Var.T3()) {
                        if (i != 2) {
                            if (e97Var.Z3()) {
                                i = 2;
                            } else {
                                i = 1;
                            }
                        }
                    } else if (e97Var.A3()) {
                        z2 = true;
                    }
                    bw1Var.o6[0].put(e97Var.f1(), e97Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = tg4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            if (!z && (g97Var = bw1Var.x5.a) != null && !g97Var.e.isEmpty() && bw1Var.x5.d == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            j.putBoolean("reply_to", z3);
            if (z3) {
                bw1Var.Wa(j, (e97) bw1Var.x5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            g97 g97Var3 = bw1Var.x5.b;
            if (g97Var3 != null) {
                i2 = g97Var3.e.size();
            }
            j.putInt("messagesCount", i2);
            j.putBoolean("canSelectTopics", true);
            rl3 rl3Var = new rl3(j);
            rl3Var.E2 = bw1Var;
            bw1Var.presentFragment(rl3Var);
        }
    }
}
