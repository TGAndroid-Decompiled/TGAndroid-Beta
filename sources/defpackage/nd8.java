package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nd8 implements ic8 {
    public final c30 a;

    public nd8(c30 c30Var) {
        this.a = c30Var;
    }

    public final void a() {
        ov1 ov1Var;
        TLRPC.Chat chat;
        qd8 qd8Var = (qd8) this.a.e;
        if (qd8Var.J && (ov1Var = qd8Var.V) != null && (chat = ov1Var.e) != null && !ae2.N(chat) && chat.slowmode_enabled && qd8Var.X != 2) {
            ij.r0(qd8Var, ue6.M0(2131745030, null), ue6.M0(2131745023, null), null);
            if (qd8Var.X == 1) {
                qd8Var.X = (byte) 2;
            }
        }
    }

    @Override
    public final void d(jc8 jc8Var) {
        boolean z;
        int intValue = ((Integer) jc8Var.getTag()).intValue();
        qd8 qd8Var = (qd8) this.a.e;
        hr6 hr6Var = qd8Var.K;
        int i = -1;
        int i2 = 1;
        if (hr6Var != null) {
            rr6 rr6Var = (rr6) hr6Var.e.get(intValue);
            boolean containsKey = qd8Var.b.containsKey(Integer.valueOf(rr6Var.C));
            z = !containsKey;
            if (!containsKey && qd8Var.I > 0 && qd8Var.b.size() >= qd8Var.I) {
                a();
                return;
            }
            if (qd8Var.e && !containsKey) {
                i = qd8Var.c.size();
            }
            jc8Var.c(i, z, true);
            qd8Var.a0(intValue, rr6Var);
        } else {
            gl.u1(qd8Var.getParentActivity().getCurrentFocus());
            vr6 vr6Var = (vr6) qd8Var.f.get(intValue);
            boolean containsKey2 = qd8Var.b.containsKey(vr6Var.B);
            z = !containsKey2;
            if (!containsKey2 && qd8Var.I > 0 && qd8Var.b.size() >= qd8Var.I) {
                a();
                return;
            }
            if (qd8Var.e && !containsKey2) {
                i = qd8Var.c.size();
            }
            jc8Var.c(i, z, true);
            qd8Var.a0(intValue, vr6Var);
        }
        if (!z) {
            i2 = 2;
        }
        qd8Var.m0(i2);
        qd8Var.t0.b();
    }
}
