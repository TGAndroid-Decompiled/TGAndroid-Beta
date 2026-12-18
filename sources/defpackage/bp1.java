package defpackage;

import android.content.DialogInterface;
public final class bp1 implements Runnable {
    public final byte a;
    public final zw1 b;
    public final ee[] c;
    public final int d;

    public bp1(zw1 zw1Var, ee[] eeVarArr, int i, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = eeVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ee[] eeVarArr = this.c;
        final zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                ee eeVar = eeVarArr[0];
                if (eeVar != null) {
                    eeVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            zw1 zw1Var2 = zw1Var;
                            switch (b2) {
                                case 0:
                                    zw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    zw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    zw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    zw1Var.showDialog(eeVarArr[0]);
                    return;
                }
                return;
            case 1:
                ee eeVar2 = eeVarArr[0];
                if (eeVar2 != null) {
                    eeVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            zw1 zw1Var2 = zw1Var;
                            switch (b2) {
                                case 0:
                                    zw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    zw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    zw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    zw1Var.showDialog(eeVarArr[0]);
                    return;
                }
                return;
            default:
                ee eeVar3 = eeVarArr[0];
                if (eeVar3 != null) {
                    eeVar3.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            zw1 zw1Var2 = zw1Var;
                            switch (b2) {
                                case 0:
                                    zw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    zw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    zw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    zw1Var.showDialog(eeVarArr[0]);
                    return;
                }
                return;
        }
    }
}
