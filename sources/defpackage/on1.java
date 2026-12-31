package defpackage;

import android.content.DialogInterface;
public final class on1 implements Runnable {
    public final byte a;
    public final wu1 b;
    public final bf[] c;
    public final int d;

    public on1(wu1 wu1Var, bf[] bfVarArr, int i, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = bfVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        bf[] bfVarArr = this.c;
        final wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                bf bfVar = bfVarArr[0];
                if (bfVar != null) {
                    bfVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            wu1 wu1Var2 = wu1Var;
                            switch (b2) {
                                case 0:
                                    wu1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    wu1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    wu1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    wu1Var.showDialog(bfVarArr[0]);
                    return;
                }
                return;
            case 1:
                bf bfVar2 = bfVarArr[0];
                if (bfVar2 != null) {
                    bfVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            wu1 wu1Var2 = wu1Var;
                            switch (b2) {
                                case 0:
                                    wu1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    wu1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    wu1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    wu1Var.showDialog(bfVarArr[0]);
                    return;
                }
                return;
            default:
                bf bfVar3 = bfVarArr[0];
                if (bfVar3 != null) {
                    bfVar3.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            wu1 wu1Var2 = wu1Var;
                            switch (b2) {
                                case 0:
                                    wu1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    wu1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    wu1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    wu1Var.showDialog(bfVarArr[0]);
                    return;
                }
                return;
        }
    }
}
