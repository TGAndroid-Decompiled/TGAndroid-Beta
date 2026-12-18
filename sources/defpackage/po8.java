package defpackage;

import org.telegram.tgnet.TLRPC;
public final class po8 implements ln8 {
    public final w92 a;

    public po8(w92 w92Var) {
        this.a = w92Var;
    }

    public final void a() {
        zw1 zw1Var;
        TLRPC.Chat chat;
        so8 so8Var = (so8) this.a.e;
        if (so8Var.M && (zw1Var = so8Var.Y) != null && (chat = zw1Var.e) != null && !dg2.N(chat) && chat.slowmode_enabled && so8Var.a0 != 2) {
            ek.r0(so8Var, on6.M0(2131744908, null), on6.M0(2131744901, null), null);
            if (so8Var.a0 == 1) {
                so8Var.a0 = (byte) 2;
            }
        }
    }

    @Override
    public final void c(mn8 mn8Var) {
        boolean z;
        int intValue = ((Integer) mn8Var.getTag()).intValue();
        so8 so8Var = (so8) this.a.e;
        f07 f07Var = so8Var.N;
        int i = -1;
        int i2 = 1;
        if (f07Var != null) {
            p07 p07Var = (p07) f07Var.e.get(intValue);
            boolean containsKey = so8Var.b.containsKey(Integer.valueOf(p07Var.C));
            z = !containsKey;
            if (!containsKey && so8Var.L > 0 && so8Var.b.size() >= so8Var.L) {
                a();
                return;
            }
            if (so8Var.e && !containsKey) {
                i = so8Var.c.size();
            }
            mn8Var.e(i, z, true);
            so8Var.i0(intValue, p07Var);
        } else {
            cm.w1(so8Var.getParentActivity().getCurrentFocus());
            t07 t07Var = (t07) so8Var.f.get(intValue);
            boolean containsKey2 = so8Var.b.containsKey(t07Var.B);
            z = !containsKey2;
            if (!containsKey2 && so8Var.L > 0 && so8Var.b.size() >= so8Var.L) {
                a();
                return;
            }
            if (so8Var.e && !containsKey2) {
                i = so8Var.c.size();
            }
            mn8Var.e(i, z, true);
            so8Var.i0(intValue, t07Var);
        }
        if (!z) {
            i2 = 2;
        }
        so8Var.u0(i2);
        so8Var.w0.q();
    }
}
