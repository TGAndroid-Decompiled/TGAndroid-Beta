package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sg8 implements nf8 {
    public final t82 a;

    public sg8(t82 t82Var) {
        this.a = t82Var;
    }

    public final void a() {
        hw1 hw1Var;
        TLRPC.Chat chat;
        vg8 vg8Var = (vg8) this.a.e;
        if (vg8Var.J && (hw1Var = vg8Var.V) != null && (chat = hw1Var.e) != null && !ve2.N(chat) && chat.slowmode_enabled && vg8Var.X != 2) {
            ck.r0(vg8Var, jh6.M0(2131744960, null), jh6.M0(2131744953, null), null);
            if (vg8Var.X == 1) {
                vg8Var.X = (byte) 2;
            }
        }
    }

    @Override
    public final void c(of8 of8Var) {
        boolean z;
        int intValue = ((Integer) of8Var.getTag()).intValue();
        vg8 vg8Var = (vg8) this.a.e;
        lt6 lt6Var = vg8Var.K;
        int i = -1;
        int i2 = 1;
        if (lt6Var != null) {
            vt6 vt6Var = (vt6) lt6Var.e.get(intValue);
            boolean containsKey = vg8Var.b.containsKey(Integer.valueOf(vt6Var.C));
            z = !containsKey;
            if (!containsKey && vg8Var.I > 0 && vg8Var.b.size() >= vg8Var.I) {
                a();
                return;
            }
            if (vg8Var.e && !containsKey) {
                i = vg8Var.c.size();
            }
            of8Var.c(i, z, true);
            vg8Var.c0(intValue, vt6Var);
        } else {
            am.w1(vg8Var.getParentActivity().getCurrentFocus());
            zt6 zt6Var = (zt6) vg8Var.f.get(intValue);
            boolean containsKey2 = vg8Var.b.containsKey(zt6Var.B);
            z = !containsKey2;
            if (!containsKey2 && vg8Var.I > 0 && vg8Var.b.size() >= vg8Var.I) {
                a();
                return;
            }
            if (vg8Var.e && !containsKey2) {
                i = vg8Var.c.size();
            }
            of8Var.c(i, z, true);
            vg8Var.c0(intValue, zt6Var);
        }
        if (!z) {
            i2 = 2;
        }
        vg8Var.o0(i2);
        vg8Var.t0.g();
    }
}
