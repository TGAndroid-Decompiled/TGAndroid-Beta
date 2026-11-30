package defpackage;

import android.content.DialogInterface;
public final class bn1 implements Runnable {
    public final byte a;
    public final cv1 b;
    public final id[] c;
    public final int d;

    public bn1(cv1 cv1Var, id[] idVarArr, int i, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = idVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        id[] idVarArr = this.c;
        final cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                id idVar = idVarArr[0];
                if (idVar != null) {
                    idVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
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
                    cv1Var.showDialog(idVarArr[0]);
                    return;
                }
                return;
            case 1:
                id idVar2 = idVarArr[0];
                if (idVar2 != null) {
                    idVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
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
                    cv1Var.showDialog(idVarArr[0]);
                    return;
                }
                return;
            default:
                id idVar3 = idVarArr[0];
                if (idVar3 != null) {
                    idVar3.setOnCancelListener(new DialogInterface.OnCancelListener() {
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
                    cv1Var.showDialog(idVarArr[0]);
                    return;
                }
                return;
        }
    }
}
