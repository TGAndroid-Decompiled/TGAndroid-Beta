package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class md4 implements Runnable {
    public final byte a;
    public final wd4 b;

    public md4(wd4 wd4Var, byte b) {
        this.a = b;
        this.b = wd4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wd4 wd4Var = this.b;
        switch (b) {
            case 0:
                if (wd4Var.X == 1 && !wd4Var.Y) {
                    wd4Var.s(-1);
                    return;
                }
                return;
            case 1:
                if (wd4Var.j) {
                    if (n21.a) {
                        qe4.b("debug_loading: " + wd4Var.I0.getName() + " pause operation, clear requests");
                    }
                    wd4Var.e(null, false, true);
                    return;
                }
                for (int i = 0; i < wd4Var.D0.size(); i++) {
                    ConnectionsManager.getInstance(wd4Var.Q).failNotRunningRequest(((vd4) wd4Var.D0.get(i)).a);
                }
                return;
            case 2:
                if (wd4Var.X == 5) {
                    wd4Var.j(1, false);
                    return;
                }
                return;
            case 3:
                wd4Var.C0.clear();
                return;
            case 4:
                wd4Var.m();
                le4.I(wd4Var.Q).e(null, null, null, null, null, wd4Var.r);
                return;
            case 5:
                wd4Var.j(0, false);
                return;
            case 6:
                wd4Var.s(-1);
                return;
            default:
                if (wd4Var.X != 3 && wd4Var.X != 2) {
                    wd4Var.X = (byte) 5;
                    md4 md4Var = new md4(wd4Var, (byte) 2);
                    qe4.b("cancelRequests with callback");
                    if (wd4Var.D0 != null) {
                        int[] iArr = new int[1];
                        for (int i2 = 0; i2 < wd4Var.D0.size(); i2++) {
                            vd4 vd4Var = (vd4) wd4Var.D0.get(i2);
                            if (vd4Var.a != 0) {
                                vd4Var.k = true;
                                vd4Var.m = new ov2(vd4Var, iArr, md4Var, (byte) 25);
                                iArr[0] = iArr[0] + 1;
                                qe4.b("cancelRequests cancel " + vd4Var.a + " with callback");
                                ConnectionsManager.getInstance(wd4Var.Q).cancelRequest(vd4Var.a, true, new qd4(vd4Var, (byte) 1));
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
