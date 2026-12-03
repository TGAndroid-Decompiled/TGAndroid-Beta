package defpackage;

import android.content.DialogInterface;
public final class bo1 implements Runnable {
    public final byte a;
    public final cw1 b;
    public final qd[] c;
    public final int d;

    public bo1(cw1 cw1Var, qd[] qdVarArr, int i, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = qdVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        qd[] qdVarArr = this.c;
        final cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                qd qdVar = qdVarArr[0];
                if (qdVar != null) {
                    qdVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            cw1 cw1Var2 = cw1Var;
                            switch (b2) {
                                case 0:
                                    cw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    cw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    cw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    cw1Var.showDialog(qdVarArr[0]);
                    return;
                }
                return;
            case 1:
                qd qdVar2 = qdVarArr[0];
                if (qdVar2 != null) {
                    qdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            cw1 cw1Var2 = cw1Var;
                            switch (b2) {
                                case 0:
                                    cw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    cw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    cw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    cw1Var.showDialog(qdVarArr[0]);
                    return;
                }
                return;
            default:
                qd qdVar3 = qdVarArr[0];
                if (qdVar3 != null) {
                    qdVar3.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            cw1 cw1Var2 = cw1Var;
                            switch (b2) {
                                case 0:
                                    cw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    cw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    cw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    cw1Var.showDialog(qdVarArr[0]);
                    return;
                }
                return;
        }
    }
}
