package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class ot1 extends cd7 {
    public final yv1 L;

    public ot1(yv1 yv1Var, Context context, yv1 yv1Var2, kn0 kn0Var, hc7 hc7Var, k2d k2dVar, bxb bxbVar, int i, yc7 yc7Var, int i2, boolean z) {
        super(context, yv1Var2, kn0Var, hc7Var, k2dVar, bxbVar, i, yc7Var, i2, z);
        this.L = yv1Var;
    }

    @Override
    public final void b() {
        dc7 dc7Var;
        pv1 pv1Var;
        yv1 yv1Var = this.L;
        pv1 pv1Var2 = yv1Var.I5;
        if (pv1Var2 != null && (dc7Var = pv1Var2.a) != null && ((pv1Var = yv1Var.C5.d) == null || pv1Var.a == null || dc7Var.j1() == yv1Var.C5.d.a.j1())) {
            return;
        }
        yv1Var.I5 = yv1Var.C5.d;
    }

    @Override
    public final void c(boolean z) {
        int i;
        boolean z2;
        boolean z3;
        fc7 fc7Var;
        int i2 = 0;
        a(false);
        yv1 yv1Var = this.L;
        hc7 hc7Var = yv1Var.C5;
        if (hc7Var != null) {
            if (!z) {
                yv1Var.J5 = true;
            }
            fc7 fc7Var2 = hc7Var.b;
            if (fc7Var2 != null) {
                int size = fc7Var2.e.size();
                i = 0;
                z2 = false;
                for (int i3 = 0; i3 < size; i3++) {
                    dc7 dc7Var = (dc7) yv1Var.C5.b.e.get(i3);
                    if (dc7Var.Q4()) {
                        i = 3;
                    } else if (dc7Var.g4()) {
                        if (i != 2) {
                            if (dc7Var.m4()) {
                                i = 2;
                            } else {
                                i = 1;
                            }
                        }
                    } else if (dc7Var.N3()) {
                        z2 = true;
                    }
                    yv1Var.t6[0].put(dc7Var.j1(), dc7Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle k = sh4.k(3, "onlySelect", "dialogsType", true);
            k.putBoolean("quote", !z);
            if (!z && (fc7Var = yv1Var.C5.a) != null && !fc7Var.e.isEmpty() && yv1Var.C5.d == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            k.putBoolean("reply_to", z3);
            if (z3) {
                yv1Var.hb(k, (dc7) yv1Var.C5.a.e.get(0));
            }
            k.putInt("hasPoll", i);
            k.putBoolean("hasInvoice", z2);
            fc7 fc7Var3 = yv1Var.C5.b;
            if (fc7Var3 != null) {
                i2 = fc7Var3.e.size();
            }
            k.putInt("messagesCount", i2);
            k.putBoolean("canSelectTopics", true);
            an3 an3Var = new an3(k);
            an3Var.H2 = yv1Var;
            yv1Var.presentFragment(an3Var);
        }
    }
}
