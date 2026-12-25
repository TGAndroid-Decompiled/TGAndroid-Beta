package defpackage;

import android.content.DialogInterface;
public final class ge2 implements Runnable {
    public final byte a;
    public final se2 b;
    public final ef[] c;
    public final int d;

    public ge2(se2 se2Var, ef[] efVarArr, int i, byte b) {
        this.a = b;
        this.b = se2Var;
        this.c = efVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ef[] efVarArr = this.c;
        final se2 se2Var = this.b;
        switch (b) {
            case 0:
                ef efVar = efVarArr[0];
                if (efVar != null) {
                    efVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            se2 se2Var2 = se2Var;
                            switch (b2) {
                                case 0:
                                    se2Var2.j0(i2);
                                    return;
                                default:
                                    se2Var2.h0(i2);
                                    return;
                            }
                        }
                    });
                    se2Var.showDialog(efVarArr[0]);
                    return;
                }
                return;
            default:
                ef efVar2 = efVarArr[0];
                if (efVar2 != null) {
                    efVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            se2 se2Var2 = se2Var;
                            switch (b2) {
                                case 0:
                                    se2Var2.j0(i2);
                                    return;
                                default:
                                    se2Var2.h0(i2);
                                    return;
                            }
                        }
                    });
                    se2Var.showDialog(efVarArr[0]);
                    return;
                }
                return;
        }
    }
}
