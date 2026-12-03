package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class pj1 implements Runnable {
    public final byte a;
    public final kk1 b;

    public pj1(kk1 kk1Var, byte b) {
        this.a = b;
        this.b = kk1Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        kk1 kk1Var = this.b;
        switch (b) {
            case 0:
                l11.u(kk1Var.getContext(), qf6.M0(2131748147, null));
                return;
            case 1:
                l11.u(kk1Var.getContext(), qf6.M0(2131748113, null));
                return;
            case 2:
                qfc qfcVar = kk1Var.X0;
                if (qfcVar != null) {
                    boolean z3 = kk1Var.f0;
                    if (kk1Var.R0 != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    lfc lfcVar = qfcVar.g3;
                    if (z == kk1Var.a1.a()) {
                        z2 = true;
                    }
                    lfcVar.O(z2);
                    if (z3 && kk1Var.R0 != -1) {
                        kk1Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                kk1Var.k1 = kk1Var.j1;
                return;
            case 4:
                kk1Var.J0.setLoading(false);
                return;
            case 5:
                kk1Var.Y0.setVisibility(8);
                return;
            case 6:
                kk1Var.Y0.setVisibility(8);
                return;
            default:
                int i = kk1Var.o0;
                pl.r(kk1Var.s1);
                if (kk1Var.j1 != kk1Var.k1) {
                    TLRPC.TL_channels_restrictSponsoredMessages tL_channels_restrictSponsoredMessages = new TLRPC.TL_channels_restrictSponsoredMessages();
                    tL_channels_restrictSponsoredMessages.channel = ah7.s1(i).h1(-kk1Var.p0);
                    tL_channels_restrictSponsoredMessages.restricted = kk1Var.j1;
                    ConnectionsManager.getInstance(i).sendRequest(tL_channels_restrictSponsoredMessages, new tj1(kk1Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
