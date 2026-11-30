package defpackage;

import android.content.DialogInterface;
public final class bn1 implements Runnable {
    public final byte a;
    public final cv1 b;
    public final hd[] c;
    public final int d;

    public bn1(cv1 cv1Var, hd[] hdVarArr, int i, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = hdVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        hd[] hdVarArr = this.c;
        final cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                hd hdVar = hdVarArr[0];
                if (hdVar != null) {
                    hdVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            cv1 cv1Var2 = cv1Var;
                            switch (b2) {
                                case 0:
                                    cv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    cv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    cv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    cv1Var.showDialog(hdVarArr[0]);
                    return;
                }
                return;
            case 1:
                hd hdVar2 = hdVarArr[0];
                if (hdVar2 != null) {
                    hdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            cv1 cv1Var2 = cv1Var;
                            switch (b2) {
                                case 0:
                                    cv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    cv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    cv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    cv1Var.showDialog(hdVarArr[0]);
                    return;
                }
                return;
            default:
                hd hdVar3 = hdVarArr[0];
                if (hdVar3 != null) {
                    hdVar3.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            cv1 cv1Var2 = cv1Var;
                            switch (b2) {
                                case 0:
                                    cv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    cv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    cv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    cv1Var.showDialog(hdVarArr[0]);
                    return;
                }
                return;
        }
    }
}
