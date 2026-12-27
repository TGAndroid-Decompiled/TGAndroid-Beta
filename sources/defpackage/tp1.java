package defpackage;

import android.content.DialogInterface;
public final class tp1 implements Runnable {
    public final byte a;
    public final rx1 b;
    public final df[] c;
    public final int d;

    public tp1(rx1 rx1Var, df[] dfVarArr, int i, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = dfVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        df[] dfVarArr = this.c;
        final rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                df dfVar = dfVarArr[0];
                if (dfVar != null) {
                    dfVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            rx1 rx1Var2 = rx1Var;
                            switch (b2) {
                                case 0:
                                    rx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    rx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    rx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    rx1Var.showDialog(dfVarArr[0]);
                    return;
                }
                return;
            case 1:
                df dfVar2 = dfVarArr[0];
                if (dfVar2 != null) {
                    dfVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            rx1 rx1Var2 = rx1Var;
                            switch (b2) {
                                case 0:
                                    rx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    rx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    rx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    rx1Var.showDialog(dfVarArr[0]);
                    return;
                }
                return;
            default:
                df dfVar3 = dfVarArr[0];
                if (dfVar3 != null) {
                    dfVar3.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            rx1 rx1Var2 = rx1Var;
                            switch (b2) {
                                case 0:
                                    rx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    rx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    rx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    rx1Var.showDialog(dfVarArr[0]);
                    return;
                }
                return;
        }
    }
}
