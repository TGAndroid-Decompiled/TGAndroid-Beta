package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class ge4 implements Runnable {
    public final byte a;
    public final qe4 b;

    public ge4(qe4 qe4Var, byte b) {
        this.a = b;
        this.b = qe4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        qe4 qe4Var = this.b;
        switch (b) {
            case 0:
                if (qe4Var.Y == 1 && !qe4Var.Z) {
                    qe4Var.q(-1);
                    return;
                }
                return;
            case 1:
                if (qe4Var.j) {
                    if (o21.a) {
                        lf4.b("debug_loading: " + qe4Var.L0.getName() + " pause operation, clear requests");
                    }
                    qe4Var.c(null, false, true);
                    return;
                }
                while (i3 < qe4Var.G0.size()) {
                    ConnectionsManager.getInstance(qe4Var.R).failNotRunningRequest(((pe4) qe4Var.G0.get(i3)).a);
                    i3++;
                }
                return;
            case 2:
                if (qe4Var.Y == 5) {
                    qe4Var.h(1, false);
                    return;
                }
                return;
            case 3:
                qe4Var.F0.clear();
                return;
            case 4:
                qe4Var.j();
                gf4.H(qe4Var.R).e(null, null, null, null, null, qe4Var.r);
                return;
            case 5:
                qe4Var.h(0, false);
                return;
            case 6:
                qe4Var.q(-1);
                return;
            default:
                if (qe4Var.Y != 3 && qe4Var.Y != 2) {
                    qe4Var.Y = (byte) 5;
                    ge4 ge4Var = new ge4(qe4Var, (byte) 2);
                    lf4.b("cancelRequests with callback");
                    if (qe4Var.G0 != null) {
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[8];
                        for (int i4 = 0; i4 < qe4Var.G0.size(); i4++) {
                            pe4 pe4Var = (pe4) qe4Var.G0.get(i4);
                            if (pe4Var.a != 0) {
                                pe4Var.j = true;
                                pe4Var.l = new d13(pe4Var, iArr, ge4Var, (byte) 23);
                                iArr[0] = iArr[0] + 1;
                                lf4.b("cancelRequests cancel " + pe4Var.a + " with callback");
                                ConnectionsManager.getInstance(qe4Var.R).cancelRequest(pe4Var.a, true, new ke4(pe4Var, (byte) 1));
                                int i5 = pe4Var.d >>> 16;
                                iArr2[i5] = iArr2[i5] + pe4Var.c;
                            }
                        }
                        while (i3 < 8) {
                            int i6 = (i3 << 16) | 2;
                            int i7 = iArr2[i3];
                            if (qe4Var.j && !ys3.d()) {
                                i = 262144;
                            } else {
                                i = 1048576;
                            }
                            if (i7 > i) {
                                if (qe4Var.u0) {
                                    i2 = qe4Var.y0;
                                } else {
                                    i2 = qe4Var.T;
                                }
                                ConnectionsManager.getInstance(qe4Var.R).discardConnection(i2, i6);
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
