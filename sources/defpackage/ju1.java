package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class ju1 extends vh7 {
    public final zw1 L;

    public ju1(zw1 zw1Var, Context context, zw1 zw1Var2, jn0 jn0Var, yg7 yg7Var, TLRPC.User user, TLRPC.Chat chat, int i, rh7 rh7Var, int i2, boolean z) {
        super(context, zw1Var2, jn0Var, yg7Var, user, chat, i, rh7Var, i2, z);
        this.L = zw1Var;
    }

    @Override
    public final void b() {
        ug7 ug7Var;
        ow1 ow1Var;
        zw1 zw1Var = this.L;
        ow1 ow1Var2 = zw1Var.G5;
        if (ow1Var2 != null && (ug7Var = ow1Var2.a) != null && ((ow1Var = zw1Var.A5.d) == null || ow1Var.a == null || ug7Var.f1() == zw1Var.A5.d.a.f1())) {
            return;
        }
        zw1Var.G5 = zw1Var.A5.d;
    }

    @Override
    public final void c(boolean z) {
        int i;
        boolean z2;
        boolean z3;
        wg7 wg7Var;
        int i2 = 0;
        a(false);
        zw1 zw1Var = this.L;
        yg7 yg7Var = zw1Var.A5;
        if (yg7Var != null) {
            if (!z) {
                zw1Var.H5 = true;
            }
            wg7 wg7Var2 = yg7Var.b;
            if (wg7Var2 != null) {
                int size = wg7Var2.e.size();
                i = 0;
                z2 = false;
                for (int i3 = 0; i3 < size; i3++) {
                    ug7 ug7Var = (ug7) zw1Var.A5.b.e.get(i3);
                    if (ug7Var.H4()) {
                        i = 3;
                    } else if (ug7Var.X3()) {
                        if (i != 2) {
                            if (ug7Var.d4()) {
                                i = 2;
                            } else {
                                i = 1;
                            }
                        }
                    } else if (ug7Var.E3()) {
                        z2 = true;
                    }
                    zw1Var.r6[0].put(ug7Var.f1(), ug7Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle k = nk4.k(3, "onlySelect", "dialogsType", true);
            k.putBoolean("quote", !z);
            if (!z && (wg7Var = zw1Var.A5.a) != null && !wg7Var.e.isEmpty() && zw1Var.A5.d == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            k.putBoolean("reply_to", z3);
            if (z3) {
                zw1Var.ab(k, (ug7) zw1Var.A5.a.e.get(0));
            }
            k.putInt("hasPoll", i);
            k.putBoolean("hasInvoice", z2);
            wg7 wg7Var3 = zw1Var.A5.b;
            if (wg7Var3 != null) {
                i2 = wg7Var3.e.size();
            }
            k.putInt("messagesCount", i2);
            k.putBoolean("canSelectTopics", true);
            bp3 bp3Var = new bp3(k);
            bp3Var.H2 = zw1Var;
            zw1Var.presentFragment(bp3Var);
        }
    }
}
