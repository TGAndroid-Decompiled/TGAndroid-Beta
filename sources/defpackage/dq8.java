package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dq8 implements xo8 {
    public final ta2 a;

    public dq8(ta2 ta2Var) {
        this.a = ta2Var;
    }

    public final void a() {
        yx1 yx1Var;
        TLRPC.Chat chat;
        gq8 gq8Var = (gq8) this.a.e;
        if (gq8Var.M && (yx1Var = gq8Var.Y) != null && (chat = yx1Var.e) != null && !hh2.N(chat) && chat.slowmode_enabled && gq8Var.a0 != 2) {
            el.r0(gq8Var, xo6.M0(2131744834, null), xo6.M0(2131744827, null), null);
            if (gq8Var.a0 == 1) {
                gq8Var.a0 = (byte) 2;
            }
        }
    }

    @Override
    public final void c(yo8 yo8Var) {
        boolean z;
        int intValue = ((Integer) yo8Var.getTag()).intValue();
        gq8 gq8Var = (gq8) this.a.e;
        q17 q17Var = gq8Var.N;
        int i = -1;
        int i2 = 1;
        if (q17Var != null) {
            a27 a27Var = (a27) q17Var.e.get(intValue);
            boolean containsKey = gq8Var.b.containsKey(Integer.valueOf(a27Var.C));
            z = !containsKey;
            if (!containsKey && gq8Var.L > 0 && gq8Var.b.size() >= gq8Var.L) {
                a();
                return;
            }
            if (gq8Var.e && !containsKey) {
                i = gq8Var.c.size();
            }
            yo8Var.e(i, z, true);
            gq8Var.i0(intValue, a27Var);
        } else {
            cn.x1(gq8Var.getParentActivity().getCurrentFocus());
            e27 e27Var = (e27) gq8Var.f.get(intValue);
            boolean containsKey2 = gq8Var.b.containsKey(e27Var.B);
            z = !containsKey2;
            if (!containsKey2 && gq8Var.L > 0 && gq8Var.b.size() >= gq8Var.L) {
                a();
                return;
            }
            if (gq8Var.e && !containsKey2) {
                i = gq8Var.c.size();
            }
            yo8Var.e(i, z, true);
            gq8Var.i0(intValue, e27Var);
        }
        if (!z) {
            i2 = 2;
        }
        gq8Var.u0(i2);
        gq8Var.w0.n();
    }
}
