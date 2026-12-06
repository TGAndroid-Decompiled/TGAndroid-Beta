package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class uj1 implements Runnable {
    public final byte a;
    public final pk1 b;

    public uj1(pk1 pk1Var, byte b) {
        this.a = b;
        this.b = pk1Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        pk1 pk1Var = this.b;
        switch (b) {
            case 0:
                q11.u(pk1Var.getContext(), fg6.M0(2131748148, null));
                return;
            case 1:
                q11.u(pk1Var.getContext(), fg6.M0(2131748114, null));
                return;
            case 2:
                mhc mhcVar = pk1Var.X0;
                if (mhcVar != null) {
                    boolean z3 = pk1Var.f0;
                    if (pk1Var.R0 != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hhc hhcVar = mhcVar.h3;
                    if (z == pk1Var.a1.a()) {
                        z2 = true;
                    }
                    hhcVar.O(z2);
                    if (z3 && pk1Var.R0 != -1) {
                        pk1Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                pk1Var.k1 = pk1Var.j1;
                return;
            case 4:
                pk1Var.J0.setLoading(false);
                return;
            case 5:
                pk1Var.Y0.setVisibility(8);
                return;
            case 6:
                pk1Var.Y0.setVisibility(8);
                return;
            default:
                int i = pk1Var.o0;
                ul.r(pk1Var.s1);
                if (pk1Var.j1 != pk1Var.k1) {
                    TLRPC.TL_channels_restrictSponsoredMessages tL_channels_restrictSponsoredMessages = new TLRPC.TL_channels_restrictSponsoredMessages();
                    tL_channels_restrictSponsoredMessages.channel = qh7.s1(i).h1(-pk1Var.p0);
                    tL_channels_restrictSponsoredMessages.restricted = pk1Var.j1;
                    ConnectionsManager.getInstance(i).sendRequest(tL_channels_restrictSponsoredMessages, new yj1(pk1Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
