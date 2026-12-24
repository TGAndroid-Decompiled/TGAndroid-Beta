package defpackage;

import android.content.DialogInterface;
public final class co1 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final de[] c;
    public final int d;

    public co1(zv1 zv1Var, de[] deVarArr, int i, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = deVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        de[] deVarArr = this.c;
        final zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            zv1 zv1Var2 = zv1Var;
                            switch (b2) {
                                case 0:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    zv1Var.showDialog(deVarArr[0]);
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
                            zv1 zv1Var2 = zv1Var;
                            switch (b2) {
                                case 0:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    zv1Var.showDialog(deVarArr[0]);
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
                            zv1 zv1Var2 = zv1Var;
                            switch (b2) {
                                case 0:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    zv1Var.showDialog(deVarArr[0]);
                    return;
                }
                return;
        }
    }
}
