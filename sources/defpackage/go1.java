package defpackage;

import android.content.DialogInterface;
public final class go1 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final de[] c;
    public final int d;

    public go1(gw1 gw1Var, de[] deVarArr, int i, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = deVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        de[] deVarArr = this.c;
        final gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            gw1 gw1Var2 = gw1Var;
                            switch (b2) {
                                case 0:
                                    gw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    gw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    gw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    gw1Var.showDialog(deVarArr[0]);
                    return;
                }
                return;
            case 1:
                de deVar2 = deVarArr[0];
                if (deVar2 != null) {
                    deVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            gw1 gw1Var2 = gw1Var;
                            switch (b2) {
                                case 0:
                                    gw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    gw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    gw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    gw1Var.showDialog(deVarArr[0]);
                    return;
                }
                return;
            default:
                de deVar3 = deVarArr[0];
                if (deVar3 != null) {
                    deVar3.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            gw1 gw1Var2 = gw1Var;
                            switch (b2) {
                                case 0:
                                    gw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    gw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    gw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    gw1Var.showDialog(deVarArr[0]);
                    return;
                }
                return;
        }
    }
}
