package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class oj4 implements Runnable {
    public final byte a;
    public final yj4 b;

    public oj4(yj4 yj4Var, byte b) {
        this.a = b;
        this.b = yj4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        yj4 yj4Var = this.b;
        switch (b) {
            case 0:
                if (yj4Var.Z == 1 && !yj4Var.a0) {
                    yj4Var.q(-1);
                    return;
                }
                return;
            case 1:
                if (yj4Var.j) {
                    if (g41.a) {
                        tk4.b("debug_loading: " + yj4Var.M0.getName() + " pause operation, clear requests");
                    }
                    yj4Var.c(null, false, true);
                    return;
                }
                while (i3 < yj4Var.H0.size()) {
                    ConnectionsManager.getInstance(yj4Var.S).failNotRunningRequest(((xj4) yj4Var.H0.get(i3)).a);
                    i3++;
                }
                return;
            case 2:
                if (yj4Var.Z == 5) {
                    yj4Var.h(1, false);
                    return;
                }
                return;
            case 3:
                yj4Var.G0.clear();
                return;
            case 4:
                yj4Var.j();
                ok4.I(yj4Var.S).e(null, null, null, null, null, yj4Var.s);
                return;
            case 5:
                yj4Var.h(0, false);
                return;
            case 6:
                yj4Var.q(-1);
                return;
            default:
                if (yj4Var.Z != 3 && yj4Var.Z != 2) {
                    yj4Var.Z = (byte) 5;
                    oj4 oj4Var = new oj4(yj4Var, (byte) 2);
                    tk4.b("cancelRequests with callback");
                    if (yj4Var.H0 != null) {
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[8];
                        for (int i4 = 0; i4 < yj4Var.H0.size(); i4++) {
                            xj4 xj4Var = (xj4) yj4Var.H0.get(i4);
                            if (xj4Var.a != 0) {
                                xj4Var.j = true;
                                xj4Var.l = new x33(xj4Var, iArr, oj4Var, (byte) 24);
                                iArr[0] = iArr[0] + 1;
                                tk4.b("cancelRequests cancel " + xj4Var.a + " with callback");
                                ConnectionsManager.getInstance(yj4Var.S).cancelRequest(xj4Var.a, true, new sj4(xj4Var, (byte) 1));
                                int i5 = xj4Var.d >>> 16;
                                iArr2[i5] = iArr2[i5] + xj4Var.c;
                            }
                        }
                        while (i3 < 8) {
                            int i6 = (i3 << 16) | 2;
                            int i7 = iArr2[i3];
                            if (yj4Var.j && !mx3.d()) {
                                i = 262144;
                            } else {
                                i = 1048576;
                            }
                            if (i7 > i) {
                                if (yj4Var.v0) {
                                    i2 = yj4Var.z0;
                                } else {
                                    i2 = yj4Var.U;
                                }
                                ConnectionsManager.getInstance(yj4Var.S).discardConnection(i2, i6);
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
