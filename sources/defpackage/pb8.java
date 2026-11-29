package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pb8 implements la8 {
    public final s30 a;

    public pb8(s30 s30Var) {
        this.a = s30Var;
    }

    public final void a() {
        zv1 zv1Var;
        TLRPC.Chat chat;
        sb8 sb8Var = (sb8) this.a.e;
        if (sb8Var.J && (zv1Var = sb8Var.V) != null && (chat = zv1Var.e) != null && !de2.N(chat) && chat.slowmode_enabled && sb8Var.X != 2) {
            jk.r0(sb8Var, nd6.M0(2131745006, null), nd6.M0(2131744999, null), null);
            if (sb8Var.X == 1) {
                sb8Var.X = (byte) 2;
            }
        }
    }

    @Override
    public final void e(ma8 ma8Var) {
        boolean z;
        int intValue = ((Integer) ma8Var.getTag()).intValue();
        sb8 sb8Var = (sb8) this.a.e;
        bq6 bq6Var = sb8Var.K;
        int i = -1;
        int i2 = 1;
        if (bq6Var != null) {
            lq6 lq6Var = (lq6) bq6Var.e.get(intValue);
            boolean containsKey = sb8Var.b.containsKey(Integer.valueOf(lq6Var.C));
            z = !containsKey;
            if (!containsKey && sb8Var.I > 0 && sb8Var.b.size() >= sb8Var.I) {
                a();
                return;
            }
            if (sb8Var.e && !containsKey) {
                i = sb8Var.c.size();
            }
            ma8Var.b(i, z, true);
            sb8Var.b0(intValue, lq6Var);
        } else {
            hm.t1(sb8Var.getParentActivity().getCurrentFocus());
            pq6 pq6Var = (pq6) sb8Var.f.get(intValue);
            boolean containsKey2 = sb8Var.b.containsKey(pq6Var.B);
            z = !containsKey2;
            if (!containsKey2 && sb8Var.I > 0 && sb8Var.b.size() >= sb8Var.I) {
                a();
                return;
            }
            if (sb8Var.e && !containsKey2) {
                i = sb8Var.c.size();
            }
            ma8Var.b(i, z, true);
            sb8Var.b0(intValue, pq6Var);
        }
        if (!z) {
            i2 = 2;
        }
        sb8Var.n0(i2);
        sb8Var.t0.k();
    }
}
