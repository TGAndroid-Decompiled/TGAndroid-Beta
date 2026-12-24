package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class ue4 implements Runnable {
    public final byte a;
    public final ef4 b;

    public ue4(ef4 ef4Var, byte b) {
        this.a = b;
        this.b = ef4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        ef4 ef4Var = this.b;
        switch (b) {
            case 0:
                if (ef4Var.Z == 1 && !ef4Var.a0) {
                    ef4Var.q(-1);
                    return;
                }
                return;
            case 1:
                if (ef4Var.j) {
                    if (l21.a) {
                        zf4.b("debug_loading: " + ef4Var.M0.getName() + " pause operation, clear requests");
                    }
                    ef4Var.c(null, false, true);
                    return;
                }
                while (i3 < ef4Var.H0.size()) {
                    ConnectionsManager.getInstance(ef4Var.S).failNotRunningRequest(((df4) ef4Var.H0.get(i3)).a);
                    i3++;
                }
                return;
            case 2:
                if (ef4Var.Z == 5) {
                    ef4Var.h(1, false);
                    return;
                }
                return;
            case 3:
                ef4Var.G0.clear();
                return;
            case 4:
                ef4Var.j();
                uf4.I(ef4Var.S).e(null, null, null, null, null, ef4Var.s);
                return;
            case 5:
                ef4Var.h(0, false);
                return;
            case 6:
                ef4Var.q(-1);
                return;
            default:
                if (ef4Var.Z != 3 && ef4Var.Z != 2) {
                    ef4Var.Z = (byte) 5;
                    ue4 ue4Var = new ue4(ef4Var, (byte) 2);
                    zf4.b("cancelRequests with callback");
                    if (ef4Var.H0 != null) {
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[8];
                        for (int i4 = 0; i4 < ef4Var.H0.size(); i4++) {
                            df4 df4Var = (df4) ef4Var.H0.get(i4);
                            if (df4Var.a != 0) {
                                df4Var.j = true;
                                df4Var.l = new n13(df4Var, iArr, ue4Var, (byte) 24);
                                iArr[0] = iArr[0] + 1;
                                zf4.b("cancelRequests cancel " + df4Var.a + " with callback");
                                ConnectionsManager.getInstance(ef4Var.S).cancelRequest(df4Var.a, true, new ye4(df4Var, (byte) 1));
                                int i5 = df4Var.d >>> 16;
                                iArr2[i5] = iArr2[i5] + df4Var.c;
                            }
                        }
                        while (i3 < 8) {
                            int i6 = (i3 << 16) | 2;
                            int i7 = iArr2[i3];
                            if (ef4Var.j && !st3.d()) {
                                i = 262144;
                            } else {
                                i = 1048576;
                            }
                            if (i7 > i) {
                                if (ef4Var.v0) {
                                    i2 = ef4Var.z0;
                                } else {
                                    i2 = ef4Var.U;
                                }
                                ConnectionsManager.getInstance(ef4Var.S).discardConnection(i2, i6);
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
