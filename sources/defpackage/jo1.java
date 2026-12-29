package defpackage;

import android.content.DialogInterface;
public final class jo1 implements Runnable {
    public final byte a;
    public final yv1 b;
    public final ze[] c;
    public final int d;

    public jo1(yv1 yv1Var, ze[] zeVarArr, int i, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = zeVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ze[] zeVarArr = this.c;
        final yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                ze zeVar = zeVarArr[0];
                if (zeVar != null) {
                    zeVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            yv1 yv1Var2 = yv1Var;
                            switch (b2) {
                                case 0:
                                    yv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    yv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    yv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    yv1Var.showDialog(zeVarArr[0]);
                    return;
                }
                return;
            case 1:
                ze zeVar2 = zeVarArr[0];
                if (zeVar2 != null) {
                    zeVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            yv1 yv1Var2 = yv1Var;
                            switch (b2) {
                                case 0:
                                    yv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    yv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    yv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    yv1Var.showDialog(zeVarArr[0]);
                    return;
                }
                return;
            default:
                ze zeVar3 = zeVarArr[0];
                if (zeVar3 != null) {
                    zeVar3.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            yv1 yv1Var2 = yv1Var;
                            switch (b2) {
                                case 0:
                                    yv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    yv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    yv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    yv1Var.showDialog(zeVarArr[0]);
                    return;
                }
                return;
        }
    }
}
