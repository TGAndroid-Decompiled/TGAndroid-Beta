package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class de4 implements Runnable {
    public final byte a;
    public final ne4 b;

    public de4(ne4 ne4Var, byte b) {
        this.a = b;
        this.b = ne4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        ne4 ne4Var = this.b;
        switch (b) {
            case 0:
                if (ne4Var.Y == 1 && !ne4Var.Z) {
                    ne4Var.q(-1);
                    return;
                }
                return;
            case 1:
                if (ne4Var.j) {
                    if (j21.a) {
                        if4.b("debug_loading: " + ne4Var.L0.getName() + " pause operation, clear requests");
                    }
                    ne4Var.c(null, false, true);
                    return;
                }
                while (i3 < ne4Var.G0.size()) {
                    ConnectionsManager.getInstance(ne4Var.R).failNotRunningRequest(((me4) ne4Var.G0.get(i3)).a);
                    i3++;
                }
                return;
            case 2:
                if (ne4Var.Y == 5) {
                    ne4Var.h(1, false);
                    return;
                }
                return;
            case 3:
                ne4Var.F0.clear();
                return;
            case 4:
                ne4Var.j();
                df4.H(ne4Var.R).e(null, null, null, null, null, ne4Var.r);
                return;
            case 5:
                ne4Var.h(0, false);
                return;
            case 6:
                ne4Var.q(-1);
                return;
            default:
                if (ne4Var.Y != 3 && ne4Var.Y != 2) {
                    ne4Var.Y = (byte) 5;
                    de4 de4Var = new de4(ne4Var, (byte) 2);
                    if4.b("cancelRequests with callback");
                    if (ne4Var.G0 != null) {
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[8];
                        for (int i4 = 0; i4 < ne4Var.G0.size(); i4++) {
                            me4 me4Var = (me4) ne4Var.G0.get(i4);
                            if (me4Var.a != 0) {
                                me4Var.j = true;
                                me4Var.l = new ix2(me4Var, iArr, de4Var, (byte) 24);
                                iArr[0] = iArr[0] + 1;
                                if4.b("cancelRequests cancel " + me4Var.a + " with callback");
                                ConnectionsManager.getInstance(ne4Var.R).cancelRequest(me4Var.a, true, new he4(me4Var, (byte) 1));
                                int i5 = me4Var.d >>> 16;
                                iArr2[i5] = iArr2[i5] + me4Var.c;
                            }
                        }
                        while (i3 < 8) {
                            int i6 = (i3 << 16) | 2;
                            int i7 = iArr2[i3];
                            if (ne4Var.j && !ws3.d()) {
                                i = 262144;
                            } else {
                                i = 1048576;
                            }
                            if (i7 > i) {
                                if (ne4Var.u0) {
                                    i2 = ne4Var.y0;
                                } else {
                                    i2 = ne4Var.T;
                                }
                                ConnectionsManager.getInstance(ne4Var.R).discardConnection(i2, i6);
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
