package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class ki4 implements Runnable {
    public final byte a;
    public final ui4 b;

    public ki4(ui4 ui4Var, byte b) {
        this.a = b;
        this.b = ui4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        ui4 ui4Var = this.b;
        switch (b) {
            case 0:
                if (ui4Var.Y == 1 && !ui4Var.Z) {
                    ui4Var.q(-1);
                    return;
                }
                return;
            case 1:
                if (ui4Var.j) {
                    if (g31.a) {
                        pj4.b("debug_loading: " + ui4Var.L0.getName() + " pause operation, clear requests");
                    }
                    ui4Var.c(null, false, true);
                    return;
                }
                while (i3 < ui4Var.G0.size()) {
                    ConnectionsManager.getInstance(ui4Var.R).failNotRunningRequest(((ti4) ui4Var.G0.get(i3)).a);
                    i3++;
                }
                return;
            case 2:
                if (ui4Var.Y == 5) {
                    ui4Var.h(1, false);
                    return;
                }
                return;
            case 3:
                ui4Var.F0.clear();
                return;
            case 4:
                ui4Var.j();
                kj4.H(ui4Var.R).e(null, null, null, null, null, ui4Var.r);
                return;
            case 5:
                ui4Var.h(0, false);
                return;
            case 6:
                ui4Var.q(-1);
                return;
            default:
                if (ui4Var.Y != 3 && ui4Var.Y != 2) {
                    ui4Var.Y = (byte) 5;
                    ki4 ki4Var = new ki4(ui4Var, (byte) 2);
                    pj4.b("cancelRequests with callback");
                    if (ui4Var.G0 != null) {
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[8];
                        for (int i4 = 0; i4 < ui4Var.G0.size(); i4++) {
                            ti4 ti4Var = (ti4) ui4Var.G0.get(i4);
                            if (ti4Var.a != 0) {
                                ti4Var.j = true;
                                ti4Var.l = new l43(ti4Var, iArr, ki4Var, (byte) 22);
                                iArr[0] = iArr[0] + 1;
                                pj4.b("cancelRequests cancel " + ti4Var.a + " with callback");
                                ConnectionsManager.getInstance(ui4Var.R).cancelRequest(ti4Var.a, true, new oi4(ti4Var, (byte) 1));
                                int i5 = ti4Var.d >>> 16;
                                iArr2[i5] = iArr2[i5] + ti4Var.c;
                            }
                        }
                        while (i3 < 8) {
                            int i6 = (i3 << 16) | 2;
                            int i7 = iArr2[i3];
                            if (ui4Var.j && !fw3.d()) {
                                i = 262144;
                            } else {
                                i = 1048576;
                            }
                            if (i7 > i) {
                                if (ui4Var.u0) {
                                    i2 = ui4Var.y0;
                                } else {
                                    i2 = ui4Var.T;
                                }
                                ConnectionsManager.getInstance(ui4Var.R).discardConnection(i2, i6);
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
