package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class pi1 implements Runnable {
    public final byte a;
    public final kj1 b;

    public pi1(kj1 kj1Var, byte b) {
        this.a = b;
        this.b = kj1Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        kj1 kj1Var = this.b;
        switch (b) {
            case 0:
                n01.u(kj1Var.getContext(), xd6.M0(2131748150, null));
                return;
            case 1:
                n01.u(kj1Var.getContext(), xd6.M0(2131748116, null));
                return;
            case 2:
                odc odcVar = kj1Var.X0;
                if (odcVar != null) {
                    boolean z3 = kj1Var.f0;
                    if (kj1Var.R0 != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jdc jdcVar = odcVar.g3;
                    if (z == kj1Var.a1.a()) {
                        z2 = true;
                    }
                    jdcVar.O(z2);
                    if (z3 && kj1Var.R0 != -1) {
                        kj1Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                kj1Var.k1 = kj1Var.j1;
                return;
            case 4:
                kj1Var.J0.setLoading(false);
                return;
            case 5:
                kj1Var.Y0.setVisibility(8);
                return;
            case 6:
                kj1Var.Y0.setVisibility(8);
                return;
            default:
                int i = kj1Var.o0;
                hl.r(kj1Var.s1);
                if (kj1Var.j1 != kj1Var.k1) {
                    TLRPC.TL_channels_restrictSponsoredMessages tL_channels_restrictSponsoredMessages = new TLRPC.TL_channels_restrictSponsoredMessages();
                    tL_channels_restrictSponsoredMessages.channel = ef7.s1(i).h1(-kj1Var.p0);
                    tL_channels_restrictSponsoredMessages.restricted = kj1Var.j1;
                    ConnectionsManager.getInstance(i).sendRequest(tL_channels_restrictSponsoredMessages, new ti1(kj1Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
