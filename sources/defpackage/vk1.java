package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class vk1 implements Runnable {
    public final byte a;
    public final rl1 b;

    public vk1(rl1 rl1Var, byte b) {
        this.a = b;
        this.b = rl1Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        rl1 rl1Var = this.b;
        switch (b) {
            case 0:
                l21.u(rl1Var.getContext(), on6.M0(2131748079, null));
                return;
            case 1:
                l21.u(rl1Var.getContext(), on6.M0(2131748045, null));
                return;
            case 2:
                qsc qscVar = rl1Var.a1;
                if (qscVar != null) {
                    boolean z3 = rl1Var.i0;
                    if (rl1Var.U0 != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ksc kscVar = qscVar.k3;
                    if (z == rl1Var.d1.a()) {
                        z2 = true;
                    }
                    kscVar.O(z2);
                    if (z3 && rl1Var.U0 != -1) {
                        rl1Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                rl1Var.n1 = rl1Var.m1;
                return;
            case 4:
                rl1Var.M0.setLoading(false);
                return;
            case 5:
                rl1Var.b1.setVisibility(8);
                return;
            case 6:
                rl1Var.b1.setVisibility(8);
                return;
            default:
                int i = rl1Var.r0;
                cm.r(rl1Var.v1);
                if (rl1Var.m1 != rl1Var.n1) {
                    TLRPC.TL_channels_restrictSponsoredMessages tL_channels_restrictSponsoredMessages = new TLRPC.TL_channels_restrictSponsoredMessages();
                    tL_channels_restrictSponsoredMessages.channel = ep7.s1(i).h1(-rl1Var.s0);
                    tL_channels_restrictSponsoredMessages.restricted = rl1Var.m1;
                    ConnectionsManager.getInstance(i).sendRequest(tL_channels_restrictSponsoredMessages, new zk1(rl1Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
