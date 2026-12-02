package defpackage;

import android.content.DialogInterface;
public final class ao1 implements Runnable {
    public final byte a;
    public final bw1 b;
    public final pd[] c;
    public final int d;

    public ao1(bw1 bw1Var, pd[] pdVarArr, int i, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = pdVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        pd[] pdVarArr = this.c;
        final bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                pd pdVar = pdVarArr[0];
                if (pdVar != null) {
                    pdVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            bw1 bw1Var2 = bw1Var;
                            switch (b2) {
                                case 0:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    bw1Var.showDialog(pdVarArr[0]);
                    return;
                }
                return;
            case 1:
                pd pdVar2 = pdVarArr[0];
                if (pdVar2 != null) {
                    pdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            bw1 bw1Var2 = bw1Var;
                            switch (b2) {
                                case 0:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    bw1Var.showDialog(pdVarArr[0]);
                    return;
                }
                return;
            default:
                pd pdVar3 = pdVarArr[0];
                if (pdVar3 != null) {
                    pdVar3.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            bw1 bw1Var2 = bw1Var;
                            switch (b2) {
                                case 0:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    bw1Var.showDialog(pdVarArr[0]);
                    return;
                }
                return;
        }
    }
}
