package defpackage;

import android.content.DialogInterface;
public final class fo1 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final wd[] c;
    public final int d;

    public fo1(gw1 gw1Var, wd[] wdVarArr, int i, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = wdVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        wd[] wdVarArr = this.c;
        final gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                wd wdVar = wdVarArr[0];
                if (wdVar != null) {
                    wdVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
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
                    gw1Var.showDialog(wdVarArr[0]);
                    return;
                }
                return;
            case 1:
                wd wdVar2 = wdVarArr[0];
                if (wdVar2 != null) {
                    wdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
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
                    gw1Var.showDialog(wdVarArr[0]);
                    return;
                }
                return;
            default:
                wd wdVar3 = wdVarArr[0];
                if (wdVar3 != null) {
                    wdVar3.setOnCancelListener(new DialogInterface.OnCancelListener() {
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
                    gw1Var.showDialog(wdVarArr[0]);
                    return;
                }
                return;
        }
    }
}
