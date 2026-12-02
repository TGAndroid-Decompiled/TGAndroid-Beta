package defpackage;

import org.telegram.tgnet.TLRPC;
public final class he8 implements cd8 {
    public final p30 a;

    public he8(p30 p30Var) {
        this.a = p30Var;
    }

    public final void a() {
        bw1 bw1Var;
        TLRPC.Chat chat;
        ke8 ke8Var = (ke8) this.a.e;
        if (ke8Var.J && (bw1Var = ke8Var.V) != null && (chat = bw1Var.e) != null && !ne2.N(chat) && chat.slowmode_enabled && ke8Var.X != 2) {
            qj.r0(ke8Var, pf6.M0(2131745025, null), pf6.M0(2131745018, null), null);
            if (ke8Var.X == 1) {
                ke8Var.X = (byte) 2;
            }
        }
    }

    @Override
    public final void d(dd8 dd8Var) {
        boolean z;
        int intValue = ((Integer) dd8Var.getTag()).intValue();
        ke8 ke8Var = (ke8) this.a.e;
        bs6 bs6Var = ke8Var.K;
        int i = -1;
        int i2 = 1;
        if (bs6Var != null) {
            ls6 ls6Var = (ls6) bs6Var.e.get(intValue);
            boolean containsKey = ke8Var.b.containsKey(Integer.valueOf(ls6Var.C));
            z = !containsKey;
            if (!containsKey && ke8Var.I > 0 && ke8Var.b.size() >= ke8Var.I) {
                a();
                return;
            }
            if (ke8Var.e && !containsKey) {
                i = ke8Var.c.size();
            }
            dd8Var.c(i, z, true);
            ke8Var.b0(intValue, ls6Var);
        } else {
            ol.u1(ke8Var.getParentActivity().getCurrentFocus());
            ps6 ps6Var = (ps6) ke8Var.f.get(intValue);
            boolean containsKey2 = ke8Var.b.containsKey(ps6Var.B);
            z = !containsKey2;
            if (!containsKey2 && ke8Var.I > 0 && ke8Var.b.size() >= ke8Var.I) {
                a();
                return;
            }
            if (ke8Var.e && !containsKey2) {
                i = ke8Var.c.size();
            }
            dd8Var.c(i, z, true);
            ke8Var.b0(intValue, ps6Var);
        }
        if (!z) {
            i2 = 2;
        }
        ke8Var.n0(i2);
        ke8Var.t0.b();
    }
}
