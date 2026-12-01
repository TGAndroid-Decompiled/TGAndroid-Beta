package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qd8 implements lc8 {
    public final c30 a;

    public qd8(c30 c30Var) {
        this.a = c30Var;
    }

    public final void a() {
        ov1 ov1Var;
        TLRPC.Chat chat;
        td8 td8Var = (td8) this.a.e;
        if (td8Var.J && (ov1Var = td8Var.V) != null && (chat = ov1Var.e) != null && !ae2.N(chat) && chat.slowmode_enabled && td8Var.X != 2) {
            ij.r0(td8Var, ve6.M0(2131745030, null), ve6.M0(2131745023, null), null);
            if (td8Var.X == 1) {
                td8Var.X = (byte) 2;
            }
        }
    }

    @Override
    public final void d(mc8 mc8Var) {
        boolean z;
        int intValue = ((Integer) mc8Var.getTag()).intValue();
        td8 td8Var = (td8) this.a.e;
        ir6 ir6Var = td8Var.K;
        int i = -1;
        int i2 = 1;
        if (ir6Var != null) {
            sr6 sr6Var = (sr6) ir6Var.e.get(intValue);
            boolean containsKey = td8Var.b.containsKey(Integer.valueOf(sr6Var.C));
            z = !containsKey;
            if (!containsKey && td8Var.I > 0 && td8Var.b.size() >= td8Var.I) {
                a();
                return;
            }
            if (td8Var.e && !containsKey) {
                i = td8Var.c.size();
            }
            mc8Var.c(i, z, true);
            td8Var.a0(intValue, sr6Var);
        } else {
            gl.u1(td8Var.getParentActivity().getCurrentFocus());
            wr6 wr6Var = (wr6) td8Var.f.get(intValue);
            boolean containsKey2 = td8Var.b.containsKey(wr6Var.B);
            z = !containsKey2;
            if (!containsKey2 && td8Var.I > 0 && td8Var.b.size() >= td8Var.I) {
                a();
                return;
            }
            if (td8Var.e && !containsKey2) {
                i = td8Var.c.size();
            }
            mc8Var.c(i, z, true);
            td8Var.a0(intValue, wr6Var);
        }
        if (!z) {
            i2 = 2;
        }
        td8Var.m0(i2);
        td8Var.t0.b();
    }
}
