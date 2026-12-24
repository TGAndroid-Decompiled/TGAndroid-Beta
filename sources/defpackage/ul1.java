package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_channels_restrictSponsoredMessages;
public final class ul1 implements Runnable {
    public final byte a;
    public final pm1 b;

    public ul1(pm1 pm1Var, byte b) {
        this.a = b;
        this.b = pm1Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        pm1 pm1Var = this.b;
        switch (b) {
            case 0:
                m31.u(pm1Var.getContext(), xo6.M0(2131748035, null));
                return;
            case 1:
                m31.u(pm1Var.getContext(), xo6.M0(2131748001, null));
                return;
            case 2:
                yuc yucVar = pm1Var.a1;
                if (yucVar != null) {
                    boolean z3 = pm1Var.i0;
                    if (pm1Var.U0 != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    suc sucVar = yucVar.j3;
                    if (z == pm1Var.d1.a()) {
                        z2 = true;
                    }
                    sucVar.O(z2);
                    if (z3 && pm1Var.U0 != -1) {
                        pm1Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                pm1Var.n1 = pm1Var.m1;
                return;
            case 4:
                pm1Var.M0.setLoading(false);
                return;
            case 5:
                pm1Var.b1.setVisibility(8);
                return;
            case 6:
                pm1Var.b1.setVisibility(8);
                return;
            default:
                int i = pm1Var.r0;
                cn.r(pm1Var.v1);
                if (pm1Var.m1 != pm1Var.n1) {
                    TLMethod_channels_restrictSponsoredMessages tLMethod_channels_restrictSponsoredMessages = new TLMethod_channels_restrictSponsoredMessages();
                    tLMethod_channels_restrictSponsoredMessages.channel = pq7.v1(i).i1(-pm1Var.s0);
                    tLMethod_channels_restrictSponsoredMessages.restricted = pm1Var.m1;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_channels_restrictSponsoredMessages, new yl1(pm1Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
