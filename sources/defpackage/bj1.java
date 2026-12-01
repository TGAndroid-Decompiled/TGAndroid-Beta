package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class bj1 implements Runnable {
    public final byte a;
    public final wj1 b;

    public bj1(wj1 wj1Var, byte b) {
        this.a = b;
        this.b = wj1Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        wj1 wj1Var = this.b;
        switch (b) {
            case 0:
                y01.u(wj1Var.getContext(), ue6.M0(2131748150, null));
                return;
            case 1:
                y01.u(wj1Var.getContext(), ue6.M0(2131748116, null));
                return;
            case 2:
                qec qecVar = wj1Var.X0;
                if (qecVar != null) {
                    boolean z3 = wj1Var.f0;
                    if (wj1Var.R0 != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    lec lecVar = qecVar.g3;
                    if (z == wj1Var.a1.a()) {
                        z2 = true;
                    }
                    lecVar.O(z2);
                    if (z3 && wj1Var.R0 != -1) {
                        wj1Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                wj1Var.k1 = wj1Var.j1;
                return;
            case 4:
                wj1Var.J0.setLoading(false);
                return;
            case 5:
                wj1Var.Y0.setVisibility(8);
                return;
            case 6:
                wj1Var.Y0.setVisibility(8);
                return;
            default:
                int i = wj1Var.o0;
                gl.r(wj1Var.s1);
                if (wj1Var.j1 != wj1Var.k1) {
                    TLRPC.TL_channels_restrictSponsoredMessages tL_channels_restrictSponsoredMessages = new TLRPC.TL_channels_restrictSponsoredMessages();
                    tL_channels_restrictSponsoredMessages.channel = fg7.s1(i).h1(-wj1Var.p0);
                    tL_channels_restrictSponsoredMessages.restricted = wj1Var.j1;
                    ConnectionsManager.getInstance(i).sendRequest(tL_channels_restrictSponsoredMessages, new fj1(wj1Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
