package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class he4 implements Runnable {
    public final byte a;
    public final re4 b;

    public he4(re4 re4Var, byte b) {
        this.a = b;
        this.b = re4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        re4 re4Var = this.b;
        switch (b) {
            case 0:
                if (re4Var.Y == 1 && !re4Var.Z) {
                    re4Var.q(-1);
                    return;
                }
                return;
            case 1:
                if (re4Var.j) {
                    if (o21.a) {
                        mf4.b("debug_loading: " + re4Var.L0.getName() + " pause operation, clear requests");
                    }
                    re4Var.c(null, false, true);
                    return;
                }
                while (i3 < re4Var.G0.size()) {
                    ConnectionsManager.getInstance(re4Var.R).failNotRunningRequest(((qe4) re4Var.G0.get(i3)).a);
                    i3++;
                }
                return;
            case 2:
                if (re4Var.Y == 5) {
                    re4Var.h(1, false);
                    return;
                }
                return;
            case 3:
                re4Var.F0.clear();
                return;
            case 4:
                re4Var.j();
                hf4.H(re4Var.R).e(null, null, null, null, null, re4Var.r);
                return;
            case 5:
                re4Var.h(0, false);
                return;
            case 6:
                re4Var.q(-1);
                return;
            default:
                if (re4Var.Y != 3 && re4Var.Y != 2) {
                    re4Var.Y = (byte) 5;
                    he4 he4Var = new he4(re4Var, (byte) 2);
                    mf4.b("cancelRequests with callback");
                    if (re4Var.G0 != null) {
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[8];
                        for (int i4 = 0; i4 < re4Var.G0.size(); i4++) {
                            qe4 qe4Var = (qe4) re4Var.G0.get(i4);
                            if (qe4Var.a != 0) {
                                qe4Var.j = true;
                                qe4Var.l = new nx2(qe4Var, iArr, he4Var, (byte) 24);
                                iArr[0] = iArr[0] + 1;
                                mf4.b("cancelRequests cancel " + qe4Var.a + " with callback");
                                ConnectionsManager.getInstance(re4Var.R).cancelRequest(qe4Var.a, true, new le4(qe4Var, (byte) 1));
                                int i5 = qe4Var.d >>> 16;
                                iArr2[i5] = iArr2[i5] + qe4Var.c;
                            }
                        }
                        while (i3 < 8) {
                            int i6 = (i3 << 16) | 2;
                            int i7 = iArr2[i3];
                            if (re4Var.j && !at3.d()) {
                                i = 262144;
                            } else {
                                i = 1048576;
                            }
                            if (i7 > i) {
                                if (re4Var.u0) {
                                    i2 = re4Var.y0;
                                } else {
                                    i2 = re4Var.T;
                                }
                                ConnectionsManager.getInstance(re4Var.R).discardConnection(i2, i6);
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
