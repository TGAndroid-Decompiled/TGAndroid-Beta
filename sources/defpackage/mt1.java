package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class mt1 extends w97 {
    public final cw1 I;

    public mt1(cw1 cw1Var, Context context, cw1 cw1Var2, jm0 jm0Var, y87 y87Var, TLRPC.User user, TLRPC.Chat chat, int i, s97 s97Var, int i2, boolean z) {
        super(context, cw1Var2, jm0Var, y87Var, user, chat, i, s97Var, i2, z);
        this.I = cw1Var;
    }

    @Override
    public final void b() {
        u87 u87Var;
        rv1 rv1Var;
        cw1 cw1Var = this.I;
        rv1 rv1Var2 = cw1Var.D5;
        if (rv1Var2 != null && (u87Var = rv1Var2.a) != null && ((rv1Var = cw1Var.x5.d) == null || rv1Var.a == null || u87Var.f1() == cw1Var.x5.d.a.f1())) {
            return;
        }
        cw1Var.D5 = cw1Var.x5.d;
    }

    @Override
    public final void c(boolean z) {
        int i;
        boolean z2;
        boolean z3;
        w87 w87Var;
        int i2 = 0;
        a(false);
        cw1 cw1Var = this.I;
        y87 y87Var = cw1Var.x5;
        if (y87Var != null) {
            if (!z) {
                cw1Var.E5 = true;
            }
            w87 w87Var2 = y87Var.b;
            if (w87Var2 != null) {
                int size = w87Var2.e.size();
                i = 0;
                z2 = false;
                for (int i3 = 0; i3 < size; i3++) {
                    u87 u87Var = (u87) cw1Var.x5.b.e.get(i3);
                    if (u87Var.D4()) {
                        i = 3;
                    } else if (u87Var.T3()) {
                        if (i != 2) {
                            if (u87Var.Z3()) {
                                i = 2;
                            } else {
                                i = 1;
                            }
                        }
                    } else if (u87Var.A3()) {
                        z2 = true;
                    }
                    cw1Var.o6[0].put(u87Var.f1(), u87Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = en4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            if (!z && (w87Var = cw1Var.x5.a) != null && !w87Var.e.isEmpty() && cw1Var.x5.d == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            j.putBoolean("reply_to", z3);
            if (z3) {
                cw1Var.Wa(j, (u87) cw1Var.x5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            w87 w87Var3 = cw1Var.x5.b;
            if (w87Var3 != null) {
                i2 = w87Var3.e.size();
            }
            j.putInt("messagesCount", i2);
            j.putBoolean("canSelectTopics", true);
            sl3 sl3Var = new sl3(j);
            sl3Var.E2 = cw1Var;
            cw1Var.presentFragment(sl3Var);
        }
    }
}
