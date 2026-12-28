package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class pf4 implements Runnable {
    public final byte a;
    public final zf4 b;

    public pf4(zf4 zf4Var, byte b) {
        this.a = b;
        this.b = zf4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zf4 zf4Var = this.b;
        switch (b) {
            case 0:
                if (zf4Var.X == 1 && !zf4Var.Y) {
                    zf4Var.s(-1);
                    return;
                }
                return;
            case 1:
                if (zf4Var.j) {
                    if (y21.a) {
                        tg4.b("debug_loading: " + zf4Var.I0.getName() + " pause operation, clear requests");
                    }
                    zf4Var.e(null, false, true);
                    return;
                }
                for (int i = 0; i < zf4Var.D0.size(); i++) {
                    ConnectionsManager.getInstance(zf4Var.Q).failNotRunningRequest(((yf4) zf4Var.D0.get(i)).a);
                }
                return;
            case 2:
                if (zf4Var.X == 5) {
                    zf4Var.j(1, false);
                    return;
                }
                return;
            case 3:
                zf4Var.C0.clear();
                return;
            case 4:
                zf4Var.m();
                og4.I(zf4Var.Q).e(null, null, null, null, null, zf4Var.r);
                return;
            case 5:
                zf4Var.j(0, false);
                return;
            case 6:
                zf4Var.s(-1);
                return;
            default:
                if (zf4Var.X != 3 && zf4Var.X != 2) {
                    zf4Var.X = (byte) 5;
                    pf4 pf4Var = new pf4(zf4Var, (byte) 2);
                    tg4.b("cancelRequests with callback");
                    if (zf4Var.D0 != null) {
                        int[] iArr = new int[1];
                        for (int i2 = 0; i2 < zf4Var.D0.size(); i2++) {
                            yf4 yf4Var = (yf4) zf4Var.D0.get(i2);
                            if (yf4Var.a != 0) {
                                yf4Var.k = true;
                                yf4Var.m = new u03(yf4Var, iArr, pf4Var, (byte) 24);
                                iArr[0] = iArr[0] + 1;
                                tg4.b("cancelRequests cancel " + yf4Var.a + " with callback");
                                ConnectionsManager.getInstance(zf4Var.Q).cancelRequest(yf4Var.a, true, new tf4(yf4Var, (byte) 1));
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
