package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class rt1 extends eb7 {
    public final hw1 I;

    public rt1(hw1 hw1Var, Context context, hw1 hw1Var2, tm0 tm0Var, ga7 ga7Var, TLRPC.User user, TLRPC.Chat chat, int i, ab7 ab7Var, int i2, boolean z) {
        super(context, hw1Var2, tm0Var, ga7Var, user, chat, i, ab7Var, i2, z);
        this.I = hw1Var;
    }

    @Override
    public final void b() {
        ca7 ca7Var;
        wv1 wv1Var;
        hw1 hw1Var = this.I;
        wv1 wv1Var2 = hw1Var.D5;
        if (wv1Var2 != null && (ca7Var = wv1Var2.a) != null && ((wv1Var = hw1Var.x5.d) == null || wv1Var.a == null || ca7Var.f1() == hw1Var.x5.d.a.f1())) {
            return;
        }
        hw1Var.D5 = hw1Var.x5.d;
    }

    @Override
    public final void c(boolean z) {
        int i;
        boolean z2;
        boolean z3;
        ea7 ea7Var;
        int i2 = 0;
        a(false);
        hw1 hw1Var = this.I;
        ga7 ga7Var = hw1Var.x5;
        if (ga7Var != null) {
            if (!z) {
                hw1Var.E5 = true;
            }
            ea7 ea7Var2 = ga7Var.b;
            if (ea7Var2 != null) {
                int size = ea7Var2.e.size();
                i = 0;
                z2 = false;
                for (int i3 = 0; i3 < size; i3++) {
                    ca7 ca7Var = (ca7) hw1Var.x5.b.e.get(i3);
                    if (ca7Var.D4()) {
                        i = 3;
                    } else if (ca7Var.T3()) {
                        if (i != 2) {
                            if (ca7Var.Z3()) {
                                i = 2;
                            } else {
                                i = 1;
                            }
                        }
                    } else if (ca7Var.A3()) {
                        z2 = true;
                    }
                    hw1Var.o6[0].put(ca7Var.f1(), ca7Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = ah4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            if (!z && (ea7Var = hw1Var.x5.a) != null && !ea7Var.e.isEmpty() && hw1Var.x5.d == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            j.putBoolean("reply_to", z3);
            if (z3) {
                hw1Var.Xa(j, (ca7) hw1Var.x5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            ea7 ea7Var3 = hw1Var.x5.b;
            if (ea7Var3 != null) {
                i2 = ea7Var3.e.size();
            }
            j.putInt("messagesCount", i2);
            j.putBoolean("canSelectTopics", true);
            am3 am3Var = new am3(j);
            am3Var.E2 = hw1Var;
            hw1Var.presentFragment(am3Var);
        }
    }
}
