package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class nj1 implements Runnable {
    public final byte a;
    public final jk1 b;

    public nj1(jk1 jk1Var, byte b) {
        this.a = b;
        this.b = jk1Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        jk1 jk1Var = this.b;
        switch (b) {
            case 0:
                m11.u(jk1Var.getContext(), nd6.M0(2131748126, null));
                return;
            case 1:
                m11.u(jk1Var.getContext(), nd6.M0(2131748092, null));
                return;
            case 2:
                scc sccVar = jk1Var.X0;
                if (sccVar != null) {
                    boolean z3 = jk1Var.f0;
                    if (jk1Var.R0 != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ncc nccVar = sccVar.g3;
                    if (z == jk1Var.a1.a()) {
                        z2 = true;
                    }
                    nccVar.O(z2);
                    if (z3 && jk1Var.R0 != -1) {
                        jk1Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                jk1Var.k1 = jk1Var.j1;
                return;
            case 4:
                jk1Var.J0.setLoading(false);
                return;
            case 5:
                jk1Var.Y0.setVisibility(8);
                return;
            case 6:
                jk1Var.Y0.setVisibility(8);
                return;
            default:
                int i = jk1Var.o0;
                hm.r(jk1Var.s1);
                if (jk1Var.j1 != jk1Var.k1) {
                    TLRPC.TL_channels_restrictSponsoredMessages tL_channels_restrictSponsoredMessages = new TLRPC.TL_channels_restrictSponsoredMessages();
                    tL_channels_restrictSponsoredMessages.channel = ye7.t1(i).i1(-jk1Var.p0);
                    tL_channels_restrictSponsoredMessages.restricted = jk1Var.j1;
                    ConnectionsManager.getInstance(i).sendRequest(tL_channels_restrictSponsoredMessages, new rj1(jk1Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
