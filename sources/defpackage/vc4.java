package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class vc4 implements Runnable {
    public final byte a;
    public final fd4 b;

    public vc4(fd4 fd4Var, byte b) {
        this.a = b;
        this.b = fd4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        fd4 fd4Var = this.b;
        switch (b) {
            case 0:
                if (fd4Var.Y == 1 && !fd4Var.Z) {
                    fd4Var.q(-1);
                    return;
                }
                return;
            case 1:
                if (fd4Var.j) {
                    if (r11.a) {
                        ae4.b("debug_loading: " + fd4Var.L0.getName() + " pause operation, clear requests");
                    }
                    fd4Var.c(null, false, true);
                    return;
                }
                while (i3 < fd4Var.G0.size()) {
                    ConnectionsManager.getInstance(fd4Var.R).failNotRunningRequest(((ed4) fd4Var.G0.get(i3)).a);
                    i3++;
                }
                return;
            case 2:
                if (fd4Var.Y == 5) {
                    fd4Var.h(1, false);
                    return;
                }
                return;
            case 3:
                fd4Var.F0.clear();
                return;
            case 4:
                fd4Var.j();
                vd4.H(fd4Var.R).e(null, null, null, null, null, fd4Var.r);
                return;
            case 5:
                fd4Var.h(0, false);
                return;
            case 6:
                fd4Var.q(-1);
                return;
            default:
                if (fd4Var.Y != 3 && fd4Var.Y != 2) {
                    fd4Var.Y = (byte) 5;
                    vc4 vc4Var = new vc4(fd4Var, (byte) 2);
                    ae4.b("cancelRequests with callback");
                    if (fd4Var.G0 != null) {
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[8];
                        for (int i4 = 0; i4 < fd4Var.G0.size(); i4++) {
                            ed4 ed4Var = (ed4) fd4Var.G0.get(i4);
                            if (ed4Var.a != 0) {
                                ed4Var.j = true;
                                ed4Var.l = new kw2(ed4Var, iArr, vc4Var, (byte) 24);
                                iArr[0] = iArr[0] + 1;
                                ae4.b("cancelRequests cancel " + ed4Var.a + " with callback");
                                ConnectionsManager.getInstance(fd4Var.R).cancelRequest(ed4Var.a, true, new zc4(ed4Var, (byte) 1));
                                int i5 = ed4Var.d >>> 16;
                                iArr2[i5] = iArr2[i5] + ed4Var.c;
                            }
                        }
                        while (i3 < 8) {
                            int i6 = (i3 << 16) | 2;
                            int i7 = iArr2[i3];
                            if (fd4Var.j && !xr3.d()) {
                                i = 262144;
                            } else {
                                i = 1048576;
                            }
                            if (i7 > i) {
                                if (fd4Var.u0) {
                                    i2 = fd4Var.y0;
                                } else {
                                    i2 = fd4Var.T;
                                }
                                ConnectionsManager.getInstance(fd4Var.R).discardConnection(i2, i6);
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
