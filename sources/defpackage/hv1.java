package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class hv1 extends gj7 {
    public final yx1 L;

    public hv1(yx1 yx1Var, Context context, yx1 yx1Var2, ko0 ko0Var, ji7 ji7Var, TLRPC.User user, TLRPC.Chat chat, int i, cj7 cj7Var, int i2, boolean z) {
        super(context, yx1Var2, ko0Var, ji7Var, user, chat, i, cj7Var, i2, z);
        this.L = yx1Var;
    }

    @Override
    public final void b() {
        fi7 fi7Var;
        nx1 nx1Var;
        yx1 yx1Var = this.L;
        nx1 nx1Var2 = yx1Var.H5;
        if (nx1Var2 != null && (fi7Var = nx1Var2.a) != null && ((nx1Var = yx1Var.B5.d) == null || nx1Var.a == null || fi7Var.i1() == yx1Var.B5.d.a.i1())) {
            return;
        }
        yx1Var.H5 = yx1Var.B5.d;
    }

    @Override
    public final void c(boolean z) {
        int i;
        boolean z2;
        boolean z3;
        hi7 hi7Var;
        int i2 = 0;
        a(false);
        yx1 yx1Var = this.L;
        ji7 ji7Var = yx1Var.B5;
        if (ji7Var != null) {
            if (!z) {
                yx1Var.I5 = true;
            }
            hi7 hi7Var2 = ji7Var.b;
            if (hi7Var2 != null) {
                int size = hi7Var2.e.size();
                i = 0;
                z2 = false;
                for (int i3 = 0; i3 < size; i3++) {
                    fi7 fi7Var = (fi7) yx1Var.B5.b.e.get(i3);
                    if (fi7Var.O4()) {
                        i = 3;
                    } else if (fi7Var.e4()) {
                        if (i != 2) {
                            if (fi7Var.k4()) {
                                i = 2;
                            } else {
                                i = 1;
                            }
                        }
                    } else if (fi7Var.L3()) {
                        z2 = true;
                    }
                    yx1Var.s6[0].put(fi7Var.i1(), fi7Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle k = rl4.k(3, "onlySelect", "dialogsType", true);
            k.putBoolean("quote", !z);
            if (!z && (hi7Var = yx1Var.B5.a) != null && !hi7Var.e.isEmpty() && yx1Var.B5.d == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            k.putBoolean("reply_to", z3);
            if (z3) {
                yx1Var.db(k, (fi7) yx1Var.B5.a.e.get(0));
            }
            k.putInt("hasPoll", i);
            k.putBoolean("hasInvoice", z2);
            hi7 hi7Var3 = yx1Var.B5.b;
            if (hi7Var3 != null) {
                i2 = hi7Var3.e.size();
            }
            k.putInt("messagesCount", i2);
            k.putBoolean("canSelectTopics", true);
            gq3 gq3Var = new gq3(k);
            gq3Var.H2 = yx1Var;
            yx1Var.presentFragment(gq3Var);
        }
    }
}
