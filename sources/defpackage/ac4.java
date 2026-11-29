package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class ac4 implements Runnable {
    public final byte a;
    public final kc4 b;

    public ac4(kc4 kc4Var, byte b) {
        this.a = b;
        this.b = kc4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        kc4 kc4Var = this.b;
        switch (b) {
            case 0:
                if (kc4Var.Y == 1 && !kc4Var.Z) {
                    kc4Var.q(-1);
                    return;
                }
                return;
            case 1:
                if (kc4Var.j) {
                    if (f21.a) {
                        fd4.b("debug_loading: " + kc4Var.L0.getName() + " pause operation, clear requests");
                    }
                    kc4Var.c(null, false, true);
                    return;
                }
                while (i3 < kc4Var.G0.size()) {
                    ConnectionsManager.getInstance(kc4Var.R).failNotRunningRequest(((jc4) kc4Var.G0.get(i3)).a);
                    i3++;
                }
                return;
            case 2:
                if (kc4Var.Y == 5) {
                    kc4Var.h(1, false);
                    return;
                }
                return;
            case 3:
                kc4Var.F0.clear();
                return;
            case 4:
                kc4Var.j();
                ad4.G(kc4Var.R).e(null, null, null, null, null, kc4Var.r);
                return;
            case 5:
                kc4Var.h(0, false);
                return;
            case 6:
                kc4Var.q(-1);
                return;
            default:
                if (kc4Var.Y != 3 && kc4Var.Y != 2) {
                    kc4Var.Y = (byte) 5;
                    ac4 ac4Var = new ac4(kc4Var, (byte) 2);
                    fd4.b("cancelRequests with callback");
                    if (kc4Var.G0 != null) {
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[8];
                        for (int i4 = 0; i4 < kc4Var.G0.size(); i4++) {
                            jc4 jc4Var = (jc4) kc4Var.G0.get(i4);
                            if (jc4Var.a != 0) {
                                jc4Var.j = true;
                                jc4Var.l = new iw2(jc4Var, iArr, ac4Var, (byte) 25);
                                iArr[0] = iArr[0] + 1;
                                fd4.b("cancelRequests cancel " + jc4Var.a + " with callback");
                                ConnectionsManager.getInstance(kc4Var.R).cancelRequest(jc4Var.a, true, new ec4(jc4Var, (byte) 1));
                                int i5 = jc4Var.d >>> 16;
                                iArr2[i5] = iArr2[i5] + jc4Var.c;
                            }
                        }
                        while (i3 < 8) {
                            int i6 = (i3 << 16) | 2;
                            int i7 = iArr2[i3];
                            if (kc4Var.j && !wr3.d()) {
                                i = 262144;
                            } else {
                                i = 1048576;
                            }
                            if (i7 > i) {
                                if (kc4Var.u0) {
                                    i2 = kc4Var.y0;
                                } else {
                                    i2 = kc4Var.T;
                                }
                                ConnectionsManager.getInstance(kc4Var.R).discardConnection(i2, i6);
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
