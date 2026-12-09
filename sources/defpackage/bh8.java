package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bh8 implements wf8 {
    public final a40 a;

    public bh8(a40 a40Var) {
        this.a = a40Var;
    }

    public final void a() {
        kw1 kw1Var;
        TLRPC.Chat chat;
        eh8 eh8Var = (eh8) this.a.e;
        if (eh8Var.J && (kw1Var = eh8Var.V) != null && (chat = kw1Var.e) != null && !we2.N(chat) && chat.slowmode_enabled && eh8Var.X != 2) {
            dk.r0(eh8Var, kh6.M0(2131744974, null), kh6.M0(2131744967, null), null);
            if (eh8Var.X == 1) {
                eh8Var.X = (byte) 2;
            }
        }
    }

    @Override
    public final void c(xf8 xf8Var) {
        boolean z;
        int intValue = ((Integer) xf8Var.getTag()).intValue();
        eh8 eh8Var = (eh8) this.a.e;
        xt6 xt6Var = eh8Var.K;
        int i = -1;
        int i2 = 1;
        if (xt6Var != null) {
            hu6 hu6Var = (hu6) xt6Var.e.get(intValue);
            boolean containsKey = eh8Var.b.containsKey(Integer.valueOf(hu6Var.C));
            z = !containsKey;
            if (!containsKey && eh8Var.I > 0 && eh8Var.b.size() >= eh8Var.I) {
                a();
                return;
            }
            if (eh8Var.e && !containsKey) {
                i = eh8Var.c.size();
            }
            xf8Var.c(i, z, true);
            eh8Var.b0(intValue, hu6Var);
        } else {
            bm.w1(eh8Var.getParentActivity().getCurrentFocus());
            lu6 lu6Var = (lu6) eh8Var.f.get(intValue);
            boolean containsKey2 = eh8Var.b.containsKey(lu6Var.B);
            z = !containsKey2;
            if (!containsKey2 && eh8Var.I > 0 && eh8Var.b.size() >= eh8Var.I) {
                a();
                return;
            }
            if (eh8Var.e && !containsKey2) {
                i = eh8Var.c.size();
            }
            xf8Var.c(i, z, true);
            eh8Var.b0(intValue, lu6Var);
        }
        if (!z) {
            i2 = 2;
        }
        eh8Var.n0(i2);
        eh8Var.t0.g();
    }
}
