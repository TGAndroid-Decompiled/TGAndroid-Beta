package defpackage;

import org.telegram.tgnet.TLRPC;
public final class oj8 implements ki8 {
    public final o82 a;

    public oj8(o82 o82Var) {
        this.a = o82Var;
    }

    public final void a() {
        zv1 zv1Var;
        TLRPC.Chat chat;
        rj8 rj8Var = (rj8) this.a.e;
        if (rj8Var.J && (zv1Var = rj8Var.V) != null && (chat = zv1Var.e) != null && !bf2.N(chat) && chat.slowmode_enabled && rj8Var.X != 2) {
            dk.r0(rj8Var, wi6.M0(2131744865, null), wi6.M0(2131744858, null), null);
            if (rj8Var.X == 1) {
                rj8Var.X = (byte) 2;
            }
        }
    }

    @Override
    public final void c(li8 li8Var) {
        boolean z;
        int intValue = ((Integer) li8Var.getTag()).intValue();
        rj8 rj8Var = (rj8) this.a.e;
        mv6 mv6Var = rj8Var.K;
        int i = -1;
        int i2 = 1;
        if (mv6Var != null) {
            xv6 xv6Var = (xv6) mv6Var.e.get(intValue);
            boolean containsKey = rj8Var.b.containsKey(Integer.valueOf(xv6Var.C));
            z = !containsKey;
            if (!containsKey && rj8Var.I > 0 && rj8Var.b.size() >= rj8Var.I) {
                a();
                return;
            }
            if (rj8Var.e && !containsKey) {
                i = rj8Var.c.size();
            }
            li8Var.e(i, z, true);
            rj8Var.b0(intValue, xv6Var);
        } else {
            bm.x1(rj8Var.getParentActivity().getCurrentFocus());
            bw6 bw6Var = (bw6) rj8Var.f.get(intValue);
            boolean containsKey2 = rj8Var.b.containsKey(bw6Var.B);
            z = !containsKey2;
            if (!containsKey2 && rj8Var.I > 0 && rj8Var.b.size() >= rj8Var.I) {
                a();
                return;
            }
            if (rj8Var.e && !containsKey2) {
                i = rj8Var.c.size();
            }
            li8Var.e(i, z, true);
            rj8Var.b0(intValue, bw6Var);
        }
        if (!z) {
            i2 = 2;
        }
        rj8Var.n0(i2);
        rj8Var.t0.h();
    }
}
