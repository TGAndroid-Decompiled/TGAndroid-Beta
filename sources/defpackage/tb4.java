package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class tb4 implements Runnable {
    public final byte a;
    public final dc4 b;

    public tb4(dc4 dc4Var, byte b) {
        this.a = b;
        this.b = dc4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        dc4 dc4Var = this.b;
        switch (b) {
            case 0:
                if (dc4Var.Y == 1 && !dc4Var.Z) {
                    dc4Var.q(-1);
                    return;
                }
                return;
            case 1:
                if (dc4Var.j) {
                    if (g11.a) {
                        yc4.b("debug_loading: " + dc4Var.L0.getName() + " pause operation, clear requests");
                    }
                    dc4Var.c(null, false, true);
                    return;
                }
                while (i3 < dc4Var.G0.size()) {
                    ConnectionsManager.getInstance(dc4Var.R).failNotRunningRequest(((cc4) dc4Var.G0.get(i3)).a);
                    i3++;
                }
                return;
            case 2:
                if (dc4Var.Y == 5) {
                    dc4Var.h(1, false);
                    return;
                }
                return;
            case 3:
                dc4Var.F0.clear();
                return;
            case 4:
                dc4Var.j();
                tc4.H(dc4Var.R).e(null, null, null, null, null, dc4Var.r);
                return;
            case 5:
                dc4Var.h(0, false);
                return;
            case 6:
                dc4Var.q(-1);
                return;
            default:
                if (dc4Var.Y != 3 && dc4Var.Y != 2) {
                    dc4Var.Y = (byte) 5;
                    tb4 tb4Var = new tb4(dc4Var, (byte) 2);
                    yc4.b("cancelRequests with callback");
                    if (dc4Var.G0 != null) {
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[8];
                        for (int i4 = 0; i4 < dc4Var.G0.size(); i4++) {
                            cc4 cc4Var = (cc4) dc4Var.G0.get(i4);
                            if (cc4Var.a != 0) {
                                cc4Var.j = true;
                                cc4Var.l = new lv2(cc4Var, iArr, tb4Var, (byte) 25);
                                iArr[0] = iArr[0] + 1;
                                yc4.b("cancelRequests cancel " + cc4Var.a + " with callback");
                                ConnectionsManager.getInstance(dc4Var.R).cancelRequest(cc4Var.a, true, new xb4(cc4Var, (byte) 1));
                                int i5 = cc4Var.d >>> 16;
                                iArr2[i5] = iArr2[i5] + cc4Var.c;
                            }
                        }
                        while (i3 < 8) {
                            int i6 = (i3 << 16) | 2;
                            int i7 = iArr2[i3];
                            if (dc4Var.j && !zq3.d()) {
                                i = 262144;
                            } else {
                                i = 1048576;
                            }
                            if (i7 > i) {
                                if (dc4Var.u0) {
                                    i2 = dc4Var.y0;
                                } else {
                                    i2 = dc4Var.T;
                                }
                                ConnectionsManager.getInstance(dc4Var.R).discardConnection(i2, i6);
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
