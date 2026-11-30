package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gb8 implements aa8 {
    public final s20 a;

    public gb8(s20 s20Var) {
        this.a = s20Var;
    }

    public final void a() {
        cv1 cv1Var;
        TLRPC.Chat chat;
        jb8 jb8Var = (jb8) this.a.e;
        if (jb8Var.J && (cv1Var = jb8Var.V) != null && (chat = cv1Var.e) != null && !fd2.N(chat) && chat.slowmode_enabled && jb8Var.X != 2) {
            ij.r0(jb8Var, sc6.M0(2131745030, null), sc6.M0(2131745023, null), null);
            if (jb8Var.X == 1) {
                jb8Var.X = (byte) 2;
            }
        }
    }

    @Override
    public final void c(ba8 ba8Var) {
        boolean z;
        int intValue = ((Integer) ba8Var.getTag()).intValue();
        jb8 jb8Var = (jb8) this.a.e;
        hp6 hp6Var = jb8Var.K;
        int i = -1;
        int i2 = 1;
        if (hp6Var != null) {
            rp6 rp6Var = (rp6) hp6Var.e.get(intValue);
            boolean containsKey = jb8Var.b.containsKey(Integer.valueOf(rp6Var.C));
            z = !containsKey;
            if (!containsKey && jb8Var.I > 0 && jb8Var.b.size() >= jb8Var.I) {
                a();
                return;
            }
            if (jb8Var.e && !containsKey) {
                i = jb8Var.c.size();
            }
            ba8Var.b(i, z, true);
            jb8Var.Z(intValue, rp6Var);
        } else {
            gl.u1(jb8Var.getParentActivity().getCurrentFocus());
            vp6 vp6Var = (vp6) jb8Var.f.get(intValue);
            boolean containsKey2 = jb8Var.b.containsKey(vp6Var.B);
            z = !containsKey2;
            if (!containsKey2 && jb8Var.I > 0 && jb8Var.b.size() >= jb8Var.I) {
                a();
                return;
            }
            if (jb8Var.e && !containsKey2) {
                i = jb8Var.c.size();
            }
            ba8Var.b(i, z, true);
            jb8Var.Z(intValue, vp6Var);
        }
        if (!z) {
            i2 = 2;
        }
        jb8Var.l0(i2);
        jb8Var.t0.h();
    }
}
