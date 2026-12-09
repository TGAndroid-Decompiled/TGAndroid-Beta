package defpackage;

import android.content.DialogInterface;
public final class ko1 implements Runnable {
    public final byte a;
    public final kw1 b;
    public final de[] c;
    public final int d;

    public ko1(kw1 kw1Var, de[] deVarArr, int i, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = deVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        de[] deVarArr = this.c;
        final kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            kw1 kw1Var2 = kw1Var;
                            switch (b2) {
                                case 0:
                                    kw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    kw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    kw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    kw1Var.showDialog(deVarArr[0]);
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
                            kw1 kw1Var2 = kw1Var;
                            switch (b2) {
                                case 0:
                                    kw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    kw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    kw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    kw1Var.showDialog(deVarArr[0]);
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
                            kw1 kw1Var2 = kw1Var;
                            switch (b2) {
                                case 0:
                                    kw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    kw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    kw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    kw1Var.showDialog(deVarArr[0]);
                    return;
                }
                return;
        }
    }
}
