package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class rt1 extends cc7 {
    public final gw1 I;

    public rt1(gw1 gw1Var, Context context, gw1 gw1Var2, tm0 tm0Var, eb7 eb7Var, TLRPC.User user, TLRPC.Chat chat, int i, yb7 yb7Var, int i2, boolean z) {
        super(context, gw1Var2, tm0Var, eb7Var, user, chat, i, yb7Var, i2, z);
        this.I = gw1Var;
    }

    @Override
    public final void b() {
        ab7 ab7Var;
        vv1 vv1Var;
        gw1 gw1Var = this.I;
        vv1 vv1Var2 = gw1Var.D5;
        if (vv1Var2 != null && (ab7Var = vv1Var2.a) != null && ((vv1Var = gw1Var.x5.d) == null || vv1Var.a == null || ab7Var.f1() == gw1Var.x5.d.a.f1())) {
            return;
        }
        gw1Var.D5 = gw1Var.x5.d;
    }

    @Override
    public final void c(boolean z) {
        int i;
        boolean z2;
        boolean z3;
        cb7 cb7Var;
        int i2 = 0;
        a(false);
        gw1 gw1Var = this.I;
        eb7 eb7Var = gw1Var.x5;
        if (eb7Var != null) {
            if (!z) {
                gw1Var.E5 = true;
            }
            cb7 cb7Var2 = eb7Var.b;
            if (cb7Var2 != null) {
                int size = cb7Var2.e.size();
                i = 0;
                z2 = false;
                for (int i3 = 0; i3 < size; i3++) {
                    ab7 ab7Var = (ab7) gw1Var.x5.b.e.get(i3);
                    if (ab7Var.E4()) {
                        i = 3;
                    } else if (ab7Var.U3()) {
                        if (i != 2) {
                            if (ab7Var.a4()) {
                                i = 2;
                            } else {
                                i = 1;
                            }
                        }
                    } else if (ab7Var.B3()) {
                        z2 = true;
                    }
                    gw1Var.o6[0].put(ab7Var.f1(), ab7Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = io4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            if (!z && (cb7Var = gw1Var.x5.a) != null && !cb7Var.e.isEmpty() && gw1Var.x5.d == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            j.putBoolean("reply_to", z3);
            if (z3) {
                gw1Var.Ta(j, (ab7) gw1Var.x5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            cb7 cb7Var3 = gw1Var.x5.b;
            if (cb7Var3 != null) {
                i2 = cb7Var3.e.size();
            }
            j.putInt("messagesCount", i2);
            j.putBoolean("canSelectTopics", true);
            om3 om3Var = new om3(j);
            om3Var.E2 = gw1Var;
            gw1Var.presentFragment(om3Var);
        }
    }
}
