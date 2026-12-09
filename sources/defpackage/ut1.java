package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class ut1 extends rb7 {
    public final kw1 I;

    public ut1(kw1 kw1Var, Context context, kw1 kw1Var2, sm0 sm0Var, ta7 ta7Var, TLRPC.User user, TLRPC.Chat chat, int i, nb7 nb7Var, int i2, boolean z) {
        super(context, kw1Var2, sm0Var, ta7Var, user, chat, i, nb7Var, i2, z);
        this.I = kw1Var;
    }

    @Override
    public final void b() {
        pa7 pa7Var;
        zv1 zv1Var;
        kw1 kw1Var = this.I;
        zv1 zv1Var2 = kw1Var.D5;
        if (zv1Var2 != null && (pa7Var = zv1Var2.a) != null && ((zv1Var = kw1Var.x5.d) == null || zv1Var.a == null || pa7Var.f1() == kw1Var.x5.d.a.f1())) {
            return;
        }
        kw1Var.D5 = kw1Var.x5.d;
    }

    @Override
    public final void c(boolean z) {
        int i;
        boolean z2;
        boolean z3;
        ra7 ra7Var;
        int i2 = 0;
        a(false);
        kw1 kw1Var = this.I;
        ta7 ta7Var = kw1Var.x5;
        if (ta7Var != null) {
            if (!z) {
                kw1Var.E5 = true;
            }
            ra7 ra7Var2 = ta7Var.b;
            if (ra7Var2 != null) {
                int size = ra7Var2.e.size();
                i = 0;
                z2 = false;
                for (int i3 = 0; i3 < size; i3++) {
                    pa7 pa7Var = (pa7) kw1Var.x5.b.e.get(i3);
                    if (pa7Var.D4()) {
                        i = 3;
                    } else if (pa7Var.T3()) {
                        if (i != 2) {
                            if (pa7Var.Z3()) {
                                i = 2;
                            } else {
                                i = 1;
                            }
                        }
                    } else if (pa7Var.A3()) {
                        z2 = true;
                    }
                    kw1Var.o6[0].put(pa7Var.f1(), pa7Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = bh4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            if (!z && (ra7Var = kw1Var.x5.a) != null && !ra7Var.e.isEmpty() && kw1Var.x5.d == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            j.putBoolean("reply_to", z3);
            if (z3) {
                kw1Var.Wa(j, (pa7) kw1Var.x5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            ra7 ra7Var3 = kw1Var.x5.b;
            if (ra7Var3 != null) {
                i2 = ra7Var3.e.size();
            }
            j.putInt("messagesCount", i2);
            j.putBoolean("canSelectTopics", true);
            bm3 bm3Var = new bm3(j);
            bm3Var.E2 = kw1Var;
            kw1Var.presentFragment(bm3Var);
        }
    }
}
