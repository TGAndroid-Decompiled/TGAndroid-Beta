package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class lt1 extends v97 {
    public final bw1 I;

    public lt1(bw1 bw1Var, Context context, bw1 bw1Var2, im0 im0Var, x87 x87Var, TLRPC.User user, TLRPC.Chat chat, int i, r97 r97Var, int i2, boolean z) {
        super(context, bw1Var2, im0Var, x87Var, user, chat, i, r97Var, i2, z);
        this.I = bw1Var;
    }

    @Override
    public final void b() {
        t87 t87Var;
        qv1 qv1Var;
        bw1 bw1Var = this.I;
        qv1 qv1Var2 = bw1Var.D5;
        if (qv1Var2 != null && (t87Var = qv1Var2.a) != null && ((qv1Var = bw1Var.x5.d) == null || qv1Var.a == null || t87Var.e1() == bw1Var.x5.d.a.e1())) {
            return;
        }
        bw1Var.D5 = bw1Var.x5.d;
    }

    @Override
    public final void c(boolean z) {
        int i;
        boolean z2;
        boolean z3;
        v87 v87Var;
        int i2 = 0;
        a(false);
        bw1 bw1Var = this.I;
        x87 x87Var = bw1Var.x5;
        if (x87Var != null) {
            if (!z) {
                bw1Var.E5 = true;
            }
            v87 v87Var2 = x87Var.b;
            if (v87Var2 != null) {
                int size = v87Var2.e.size();
                i = 0;
                z2 = false;
                for (int i3 = 0; i3 < size; i3++) {
                    t87 t87Var = (t87) bw1Var.x5.b.e.get(i3);
                    if (t87Var.C4()) {
                        i = 3;
                    } else if (t87Var.S3()) {
                        if (i != 2) {
                            if (t87Var.Y3()) {
                                i = 2;
                            } else {
                                i = 1;
                            }
                        }
                    } else if (t87Var.z3()) {
                        z2 = true;
                    }
                    bw1Var.o6[0].put(t87Var.e1(), t87Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = jg4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            if (!z && (v87Var = bw1Var.x5.a) != null && !v87Var.e.isEmpty() && bw1Var.x5.d == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            j.putBoolean("reply_to", z3);
            if (z3) {
                bw1Var.Wa(j, (t87) bw1Var.x5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            v87 v87Var3 = bw1Var.x5.b;
            if (v87Var3 != null) {
                i2 = v87Var3.e.size();
            }
            j.putInt("messagesCount", i2);
            j.putBoolean("canSelectTopics", true);
            rl3 rl3Var = new rl3(j);
            rl3Var.E2 = bw1Var;
            bw1Var.presentFragment(rl3Var);
        }
    }
}
