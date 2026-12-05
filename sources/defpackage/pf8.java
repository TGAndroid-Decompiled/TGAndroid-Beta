package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pf8 implements ke8 {
    public final q30 a;

    public pf8(q30 q30Var) {
        this.a = q30Var;
    }

    public final void a() {
        bw1 bw1Var;
        TLRPC.Chat chat;
        sf8 sf8Var = (sf8) this.a.e;
        if (sf8Var.J && (bw1Var = sf8Var.V) != null && (chat = bw1Var.e) != null && !ne2.N(chat) && chat.slowmode_enabled && sf8Var.X != 2) {
            rj.r0(sf8Var, ag6.M0(2131744982, null), ag6.M0(2131744975, null), null);
            if (sf8Var.X == 1) {
                sf8Var.X = (byte) 2;
            }
        }
    }

    @Override
    public final void d(le8 le8Var) {
        boolean z;
        int intValue = ((Integer) le8Var.getTag()).intValue();
        sf8 sf8Var = (sf8) this.a.e;
        ms6 ms6Var = sf8Var.K;
        int i = -1;
        int i2 = 1;
        if (ms6Var != null) {
            ws6 ws6Var = (ws6) ms6Var.e.get(intValue);
            boolean containsKey = sf8Var.b.containsKey(Integer.valueOf(ws6Var.C));
            z = !containsKey;
            if (!containsKey && sf8Var.I > 0 && sf8Var.b.size() >= sf8Var.I) {
                a();
                return;
            }
            if (sf8Var.e && !containsKey) {
                i = sf8Var.c.size();
            }
            le8Var.c(i, z, true);
            sf8Var.b0(intValue, ws6Var);
        } else {
            pl.v1(sf8Var.getParentActivity().getCurrentFocus());
            at6 at6Var = (at6) sf8Var.f.get(intValue);
            boolean containsKey2 = sf8Var.b.containsKey(at6Var.B);
            z = !containsKey2;
            if (!containsKey2 && sf8Var.I > 0 && sf8Var.b.size() >= sf8Var.I) {
                a();
                return;
            }
            if (sf8Var.e && !containsKey2) {
                i = sf8Var.c.size();
            }
            le8Var.c(i, z, true);
            sf8Var.b0(intValue, at6Var);
        }
        if (!z) {
            i2 = 2;
        }
        sf8Var.n0(i2);
        sf8Var.t0.h();
    }
}
