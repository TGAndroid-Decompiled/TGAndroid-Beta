package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class uc4 implements Runnable {
    public final byte a;
    public final ed4 b;

    public uc4(ed4 ed4Var, byte b) {
        this.a = b;
        this.b = ed4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        ed4 ed4Var = this.b;
        switch (b) {
            case 0:
                if (ed4Var.Y == 1 && !ed4Var.Z) {
                    ed4Var.q(-1);
                    return;
                }
                return;
            case 1:
                if (ed4Var.j) {
                    if (r11.a) {
                        zd4.b("debug_loading: " + ed4Var.L0.getName() + " pause operation, clear requests");
                    }
                    ed4Var.c(null, false, true);
                    return;
                }
                while (i3 < ed4Var.G0.size()) {
                    ConnectionsManager.getInstance(ed4Var.R).failNotRunningRequest(((dd4) ed4Var.G0.get(i3)).a);
                    i3++;
                }
                return;
            case 2:
                if (ed4Var.Y == 5) {
                    ed4Var.h(1, false);
                    return;
                }
                return;
            case 3:
                ed4Var.F0.clear();
                return;
            case 4:
                ed4Var.j();
                ud4.H(ed4Var.R).e(null, null, null, null, null, ed4Var.r);
                return;
            case 5:
                ed4Var.h(0, false);
                return;
            case 6:
                ed4Var.q(-1);
                return;
            default:
                if (ed4Var.Y != 3 && ed4Var.Y != 2) {
                    ed4Var.Y = (byte) 5;
                    uc4 uc4Var = new uc4(ed4Var, (byte) 2);
                    zd4.b("cancelRequests with callback");
                    if (ed4Var.G0 != null) {
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[8];
                        for (int i4 = 0; i4 < ed4Var.G0.size(); i4++) {
                            dd4 dd4Var = (dd4) ed4Var.G0.get(i4);
                            if (dd4Var.a != 0) {
                                dd4Var.j = true;
                                dd4Var.l = new kw2(dd4Var, iArr, uc4Var, (byte) 24);
                                iArr[0] = iArr[0] + 1;
                                zd4.b("cancelRequests cancel " + dd4Var.a + " with callback");
                                ConnectionsManager.getInstance(ed4Var.R).cancelRequest(dd4Var.a, true, new yc4(dd4Var, (byte) 1));
                                int i5 = dd4Var.d >>> 16;
                                iArr2[i5] = iArr2[i5] + dd4Var.c;
                            }
                        }
                        while (i3 < 8) {
                            int i6 = (i3 << 16) | 2;
                            int i7 = iArr2[i3];
                            if (ed4Var.j && !wr3.d()) {
                                i = 262144;
                            } else {
                                i = 1048576;
                            }
                            if (i7 > i) {
                                if (ed4Var.u0) {
                                    i2 = ed4Var.y0;
                                } else {
                                    i2 = ed4Var.T;
                                }
                                ConnectionsManager.getInstance(ed4Var.R).discardConnection(i2, i6);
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
