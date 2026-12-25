package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class mj4 implements Runnable {
    public final byte a;
    public final wj4 b;

    public mj4(wj4 wj4Var, byte b) {
        this.a = b;
        this.b = wj4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        wj4 wj4Var = this.b;
        switch (b) {
            case 0:
                if (wj4Var.Z == 1 && !wj4Var.a0) {
                    wj4Var.q(-1);
                    return;
                }
                return;
            case 1:
                if (wj4Var.j) {
                    if (e41.a) {
                        rk4.b("debug_loading: " + wj4Var.M0.getName() + " pause operation, clear requests");
                    }
                    wj4Var.c(null, false, true);
                    return;
                }
                while (i3 < wj4Var.H0.size()) {
                    ConnectionsManager.getInstance(wj4Var.S).failNotRunningRequest(((vj4) wj4Var.H0.get(i3)).a);
                    i3++;
                }
                return;
            case 2:
                if (wj4Var.Z == 5) {
                    wj4Var.h(1, false);
                    return;
                }
                return;
            case 3:
                wj4Var.G0.clear();
                return;
            case 4:
                wj4Var.j();
                mk4.I(wj4Var.S).e(null, null, null, null, null, wj4Var.s);
                return;
            case 5:
                wj4Var.h(0, false);
                return;
            case 6:
                wj4Var.q(-1);
                return;
            default:
                if (wj4Var.Z != 3 && wj4Var.Z != 2) {
                    wj4Var.Z = (byte) 5;
                    mj4 mj4Var = new mj4(wj4Var, (byte) 2);
                    rk4.b("cancelRequests with callback");
                    if (wj4Var.H0 != null) {
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[8];
                        for (int i4 = 0; i4 < wj4Var.H0.size(); i4++) {
                            vj4 vj4Var = (vj4) wj4Var.H0.get(i4);
                            if (vj4Var.a != 0) {
                                vj4Var.j = true;
                                vj4Var.l = new v33(vj4Var, iArr, mj4Var, (byte) 24);
                                iArr[0] = iArr[0] + 1;
                                rk4.b("cancelRequests cancel " + vj4Var.a + " with callback");
                                ConnectionsManager.getInstance(wj4Var.S).cancelRequest(vj4Var.a, true, new qj4(vj4Var, (byte) 1));
                                int i5 = vj4Var.d >>> 16;
                                iArr2[i5] = iArr2[i5] + vj4Var.c;
                            }
                        }
                        while (i3 < 8) {
                            int i6 = (i3 << 16) | 2;
                            int i7 = iArr2[i3];
                            if (wj4Var.j && !kx3.d()) {
                                i = 262144;
                            } else {
                                i = 1048576;
                            }
                            if (i7 > i) {
                                if (wj4Var.v0) {
                                    i2 = wj4Var.z0;
                                } else {
                                    i2 = wj4Var.U;
                                }
                                ConnectionsManager.getInstance(wj4Var.S).discardConnection(i2, i6);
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
