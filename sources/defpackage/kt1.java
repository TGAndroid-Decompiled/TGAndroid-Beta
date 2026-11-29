package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class kt1 extends t77 {
    public final zv1 I;

    public kt1(zv1 zv1Var, Context context, zv1 zv1Var2, lm0 lm0Var, w67 w67Var, TLRPC.User user, TLRPC.Chat chat, int i, p77 p77Var, int i2, boolean z) {
        super(context, zv1Var2, lm0Var, w67Var, user, chat, i, p77Var, i2, z);
        this.I = zv1Var;
    }

    @Override
    public final void b() {
        s67 s67Var;
        ov1 ov1Var;
        zv1 zv1Var = this.I;
        ov1 ov1Var2 = zv1Var.D5;
        if (ov1Var2 != null && (s67Var = ov1Var2.a) != null && ((ov1Var = zv1Var.x5.d) == null || ov1Var.a == null || s67Var.e1() == zv1Var.x5.d.a.e1())) {
            return;
        }
        zv1Var.D5 = zv1Var.x5.d;
    }

    @Override
    public final void c(boolean z) {
        int i;
        boolean z2;
        boolean z3;
        u67 u67Var;
        int i2 = 0;
        a(false);
        zv1 zv1Var = this.I;
        w67 w67Var = zv1Var.x5;
        if (w67Var != null) {
            if (!z) {
                zv1Var.E5 = true;
            }
            u67 u67Var2 = w67Var.b;
            if (u67Var2 != null) {
                int size = u67Var2.e.size();
                i = 0;
                z2 = false;
                for (int i3 = 0; i3 < size; i3++) {
                    s67 s67Var = (s67) zv1Var.x5.b.e.get(i3);
                    if (s67Var.C4()) {
                        i = 3;
                    } else if (s67Var.S3()) {
                        if (i != 2) {
                            if (s67Var.Y3()) {
                                i = 2;
                            } else {
                                i = 1;
                            }
                        }
                    } else if (s67Var.z3()) {
                        z2 = true;
                    }
                    zv1Var.o6[0].put(s67Var.e1(), s67Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = te4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            if (!z && (u67Var = zv1Var.x5.a) != null && !u67Var.e.isEmpty() && zv1Var.x5.d == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            j.putBoolean("reply_to", z3);
            if (z3) {
                zv1Var.Xa(j, (s67) zv1Var.x5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            u67 u67Var3 = zv1Var.x5.b;
            if (u67Var3 != null) {
                i2 = u67Var3.e.size();
            }
            j.putInt("messagesCount", i2);
            j.putBoolean("canSelectTopics", true);
            bl3 bl3Var = new bl3(j);
            bl3Var.E2 = zv1Var;
            zv1Var.presentFragment(bl3Var);
        }
    }
}
