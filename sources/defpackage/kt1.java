package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class kt1 extends hd7 {
    public final zv1 I;

    public kt1(zv1 zv1Var, Context context, zv1 zv1Var2, sm0 sm0Var, jc7 jc7Var, TLRPC.User user, TLRPC.Chat chat, int i, dd7 dd7Var, int i2, boolean z) {
        super(context, zv1Var2, sm0Var, jc7Var, user, chat, i, dd7Var, i2, z);
        this.I = zv1Var;
    }

    @Override
    public final void b() {
        fc7 fc7Var;
        ov1 ov1Var;
        zv1 zv1Var = this.I;
        ov1 ov1Var2 = zv1Var.E5;
        if (ov1Var2 != null && (fc7Var = ov1Var2.a) != null && ((ov1Var = zv1Var.y5.d) == null || ov1Var.a == null || fc7Var.i1() == zv1Var.y5.d.a.i1())) {
            return;
        }
        zv1Var.E5 = zv1Var.y5.d;
    }

    @Override
    public final void c(boolean z) {
        int i;
        boolean z2;
        boolean z3;
        hc7 hc7Var;
        int i2 = 0;
        a(false);
        zv1 zv1Var = this.I;
        jc7 jc7Var = zv1Var.y5;
        if (jc7Var != null) {
            if (!z) {
                zv1Var.F5 = true;
            }
            hc7 hc7Var2 = jc7Var.b;
            if (hc7Var2 != null) {
                int size = hc7Var2.e.size();
                i = 0;
                z2 = false;
                for (int i3 = 0; i3 < size; i3++) {
                    fc7 fc7Var = (fc7) zv1Var.y5.b.e.get(i3);
                    if (fc7Var.M4()) {
                        i = 3;
                    } else if (fc7Var.c4()) {
                        if (i != 2) {
                            if (fc7Var.i4()) {
                                i = 2;
                            } else {
                                i = 1;
                            }
                        }
                    } else if (fc7Var.J3()) {
                        z2 = true;
                    }
                    zv1Var.p6[0].put(fc7Var.i1(), fc7Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = ho4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            if (!z && (hc7Var = zv1Var.y5.a) != null && !hc7Var.e.isEmpty() && zv1Var.y5.d == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            j.putBoolean("reply_to", z3);
            if (z3) {
                zv1Var.Va(j, (fc7) zv1Var.y5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            hc7 hc7Var3 = zv1Var.y5.b;
            if (hc7Var3 != null) {
                i2 = hc7Var3.e.size();
            }
            j.putInt("messagesCount", i2);
            j.putBoolean("canSelectTopics", true);
            om3 om3Var = new om3(j);
            om3Var.E2 = zv1Var;
            zv1Var.presentFragment(om3Var);
        }
    }
}
