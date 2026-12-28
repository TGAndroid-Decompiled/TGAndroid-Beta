package defpackage;

import org.telegram.tgnet.TLRPC;
public final class oza implements d8f {
    public final byte a;
    public final c3b b;

    public oza(c3b c3bVar, byte b) {
        this.a = b;
        this.b = c3bVar;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                c3bVar.dismiss();
                return;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    c3bVar.P0 = true;
                }
                c3bVar.dismiss();
                return;
            case 2:
                yfd yfdVar = (yfd) obj;
                if (yfdVar == null) {
                    c3bVar.getClass();
                    return;
                }
                c3bVar.s3 = yfdVar.sample_attributes;
                c3bVar.t3 = yfdVar.prices;
                c3bVar.u3 = yfdVar.next_prices;
                c3bVar.e2();
                return;
            default:
                dmc dmcVar = (dmc) obj;
                c3bVar.K2 = false;
                c3bVar.L2 = true;
                if (dmcVar != null) {
                    c3bVar.q3 = Boolean.valueOf(dmcVar.unsaved);
                    xa7 xa7Var = c3bVar.E2;
                    if (xa7Var != null && (message = xa7Var.k) != null) {
                        ibc ibcVar = message.action;
                        if (ibcVar instanceof gec) {
                            gec gecVar = (gec) ibcVar;
                            boolean z = gecVar.saved;
                            boolean z2 = !dmcVar.unsaved;
                            if (z != z2) {
                                gecVar.saved = z2;
                            } else {
                                return;
                            }
                        } else if (ibcVar instanceof cec) {
                            cec cecVar = (cec) ibcVar;
                            boolean z3 = cecVar.saved;
                            boolean z4 = !dmcVar.unsaved;
                            if (z3 != z4) {
                                cecVar.saved = z4;
                            } else {
                                return;
                            }
                        }
                        c3bVar.l2(xa7Var, null);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
