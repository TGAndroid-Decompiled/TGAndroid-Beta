package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class qd4 implements Runnable {
    public final byte a;
    public final ae4 b;

    public qd4(ae4 ae4Var, byte b) {
        this.a = b;
        this.b = ae4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        ae4 ae4Var = this.b;
        switch (b) {
            case 0:
                if (ae4Var.Y == 1 && !ae4Var.Z) {
                    ae4Var.q(-1);
                    return;
                }
                return;
            case 1:
                if (ae4Var.j) {
                    if (d21.a) {
                        ve4.b("debug_loading: " + ae4Var.L0.getName() + " pause operation, clear requests");
                    }
                    ae4Var.c(null, false, true);
                    return;
                }
                while (i3 < ae4Var.G0.size()) {
                    ConnectionsManager.getInstance(ae4Var.R).failNotRunningRequest(((zd4) ae4Var.G0.get(i3)).a);
                    i3++;
                }
                return;
            case 2:
                if (ae4Var.Y == 5) {
                    ae4Var.h(1, false);
                    return;
                }
                return;
            case 3:
                ae4Var.F0.clear();
                return;
            case 4:
                ae4Var.j();
                qe4.H(ae4Var.R).e(null, null, null, null, null, ae4Var.r);
                return;
            case 5:
                ae4Var.h(0, false);
                return;
            case 6:
                ae4Var.q(-1);
                return;
            default:
                if (ae4Var.Y != 3 && ae4Var.Y != 2) {
                    ae4Var.Y = (byte) 5;
                    qd4 qd4Var = new qd4(ae4Var, (byte) 2);
                    ve4.b("cancelRequests with callback");
                    if (ae4Var.G0 != null) {
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[8];
                        for (int i4 = 0; i4 < ae4Var.G0.size(); i4++) {
                            zd4 zd4Var = (zd4) ae4Var.G0.get(i4);
                            if (zd4Var.a != 0) {
                                zd4Var.j = true;
                                zd4Var.l = new dx2(zd4Var, iArr, qd4Var, (byte) 24);
                                iArr[0] = iArr[0] + 1;
                                ve4.b("cancelRequests cancel " + zd4Var.a + " with callback");
                                ConnectionsManager.getInstance(ae4Var.R).cancelRequest(zd4Var.a, true, new ud4(zd4Var, (byte) 1));
                                int i5 = zd4Var.d >>> 16;
                                iArr2[i5] = iArr2[i5] + zd4Var.c;
                            }
                        }
                        while (i3 < 8) {
                            int i6 = (i3 << 16) | 2;
                            int i7 = iArr2[i3];
                            if (ae4Var.j && !qs3.d()) {
                                i = 262144;
                            } else {
                                i = 1048576;
                            }
                            if (i7 > i) {
                                if (ae4Var.u0) {
                                    i2 = ae4Var.y0;
                                } else {
                                    i2 = ae4Var.T;
                                }
                                ConnectionsManager.getInstance(ae4Var.R).discardConnection(i2, i6);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
