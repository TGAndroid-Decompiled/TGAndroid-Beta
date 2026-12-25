package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_channels_restrictSponsoredMessages;
public final class sl1 implements Runnable {
    public final byte a;
    public final nm1 b;

    public sl1(nm1 nm1Var, byte b) {
        this.a = b;
        this.b = nm1Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        nm1 nm1Var = this.b;
        switch (b) {
            case 0:
                k31.u(nm1Var.getContext(), uo6.M0(2131748038, null));
                return;
            case 1:
                k31.u(nm1Var.getContext(), uo6.M0(2131748004, null));
                return;
            case 2:
                ptc ptcVar = nm1Var.a1;
                if (ptcVar != null) {
                    boolean z3 = nm1Var.i0;
                    if (nm1Var.U0 != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jtc jtcVar = ptcVar.j3;
                    if (z == nm1Var.d1.a()) {
                        z2 = true;
                    }
                    jtcVar.O(z2);
                    if (z3 && nm1Var.U0 != -1) {
                        nm1Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                nm1Var.n1 = nm1Var.m1;
                return;
            case 4:
                nm1Var.M0.setLoading(false);
                return;
            case 5:
                nm1Var.b1.setVisibility(8);
                return;
            case 6:
                nm1Var.b1.setVisibility(8);
                return;
            default:
                int i = nm1Var.r0;
                cn.r(nm1Var.v1);
                if (nm1Var.m1 != nm1Var.n1) {
                    TLMethod_channels_restrictSponsoredMessages tLMethod_channels_restrictSponsoredMessages = new TLMethod_channels_restrictSponsoredMessages();
                    tLMethod_channels_restrictSponsoredMessages.channel = cq7.w1(i).j1(-nm1Var.s0);
                    tLMethod_channels_restrictSponsoredMessages.restricted = nm1Var.m1;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_channels_restrictSponsoredMessages, new wl1(nm1Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
