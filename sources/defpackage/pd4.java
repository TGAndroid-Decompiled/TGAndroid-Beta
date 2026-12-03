package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class pd4 implements Runnable {
    public final byte a;
    public final zd4 b;

    public pd4(zd4 zd4Var, byte b) {
        this.a = b;
        this.b = zd4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        zd4 zd4Var = this.b;
        switch (b) {
            case 0:
                if (zd4Var.Y == 1 && !zd4Var.Z) {
                    zd4Var.q(-1);
                    return;
                }
                return;
            case 1:
                if (zd4Var.j) {
                    if (d21.a) {
                        ue4.b("debug_loading: " + zd4Var.L0.getName() + " pause operation, clear requests");
                    }
                    zd4Var.c(null, false, true);
                    return;
                }
                while (i3 < zd4Var.G0.size()) {
                    ConnectionsManager.getInstance(zd4Var.R).failNotRunningRequest(((yd4) zd4Var.G0.get(i3)).a);
                    i3++;
                }
                return;
            case 2:
                if (zd4Var.Y == 5) {
                    zd4Var.h(1, false);
                    return;
                }
                return;
            case 3:
                zd4Var.F0.clear();
                return;
            case 4:
                zd4Var.j();
                pe4.H(zd4Var.R).e(null, null, null, null, null, zd4Var.r);
                return;
            case 5:
                zd4Var.h(0, false);
                return;
            case 6:
                zd4Var.q(-1);
                return;
            default:
                if (zd4Var.Y != 3 && zd4Var.Y != 2) {
                    zd4Var.Y = (byte) 5;
                    pd4 pd4Var = new pd4(zd4Var, (byte) 2);
                    ue4.b("cancelRequests with callback");
                    if (zd4Var.G0 != null) {
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[8];
                        for (int i4 = 0; i4 < zd4Var.G0.size(); i4++) {
                            yd4 yd4Var = (yd4) zd4Var.G0.get(i4);
                            if (yd4Var.a != 0) {
                                yd4Var.j = true;
                                yd4Var.l = new dx2(yd4Var, iArr, pd4Var, (byte) 24);
                                iArr[0] = iArr[0] + 1;
                                ue4.b("cancelRequests cancel " + yd4Var.a + " with callback");
                                ConnectionsManager.getInstance(zd4Var.R).cancelRequest(yd4Var.a, true, new td4(yd4Var, (byte) 1));
                                int i5 = yd4Var.d >>> 16;
                                iArr2[i5] = iArr2[i5] + yd4Var.c;
                            }
                        }
                        while (i3 < 8) {
                            int i6 = (i3 << 16) | 2;
                            int i7 = iArr2[i3];
                            if (zd4Var.j && !qs3.d()) {
                                i = 262144;
                            } else {
                                i = 1048576;
                            }
                            if (i7 > i) {
                                if (zd4Var.u0) {
                                    i2 = zd4Var.y0;
                                } else {
                                    i2 = zd4Var.T;
                                }
                                ConnectionsManager.getInstance(zd4Var.R).discardConnection(i2, i6);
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
