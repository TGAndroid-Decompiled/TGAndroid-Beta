package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class qf4 implements Runnable {
    public final byte a;
    public final ag4 b;

    public qf4(ag4 ag4Var, byte b) {
        this.a = b;
        this.b = ag4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ag4 ag4Var = this.b;
        switch (b) {
            case 0:
                if (ag4Var.X == 1 && !ag4Var.Y) {
                    ag4Var.s(-1);
                    return;
                }
                return;
            case 1:
                if (ag4Var.j) {
                    if (z21.a) {
                        ug4.b("debug_loading: " + ag4Var.I0.getName() + " pause operation, clear requests");
                    }
                    ag4Var.e(null, false, true);
                    return;
                }
                for (int i = 0; i < ag4Var.D0.size(); i++) {
                    ConnectionsManager.getInstance(ag4Var.Q).failNotRunningRequest(((zf4) ag4Var.D0.get(i)).a);
                }
                return;
            case 2:
                if (ag4Var.X == 5) {
                    ag4Var.j(1, false);
                    return;
                }
                return;
            case 3:
                ag4Var.C0.clear();
                return;
            case 4:
                ag4Var.m();
                pg4.I(ag4Var.Q).e(null, null, null, null, null, ag4Var.r);
                return;
            case 5:
                ag4Var.j(0, false);
                return;
            case 6:
                ag4Var.s(-1);
                return;
            default:
                if (ag4Var.X != 3 && ag4Var.X != 2) {
                    ag4Var.X = (byte) 5;
                    qf4 qf4Var = new qf4(ag4Var, (byte) 2);
                    ug4.b("cancelRequests with callback");
                    if (ag4Var.D0 != null) {
                        int[] iArr = new int[1];
                        for (int i2 = 0; i2 < ag4Var.D0.size(); i2++) {
                            zf4 zf4Var = (zf4) ag4Var.D0.get(i2);
                            if (zf4Var.a != 0) {
                                zf4Var.k = true;
                                zf4Var.m = new ex2(zf4Var, iArr, qf4Var, (byte) 25);
                                iArr[0] = iArr[0] + 1;
                                ug4.b("cancelRequests cancel " + zf4Var.a + " with callback");
                                ConnectionsManager.getInstance(ag4Var.Q).cancelRequest(zf4Var.a, true, new uf4(zf4Var, (byte) 1));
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
