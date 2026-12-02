package defpackage;

import android.content.DialogInterface;
public final class qb2 implements Runnable {
    public final byte a;
    public final cc2 b;
    public final pd[] c;
    public final int d;

    public qb2(cc2 cc2Var, pd[] pdVarArr, int i, byte b) {
        this.a = b;
        this.b = cc2Var;
        this.c = pdVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        pd[] pdVarArr = this.c;
        final cc2 cc2Var = this.b;
        switch (b) {
            case 0:
                pd pdVar = pdVarArr[0];
                if (pdVar != null) {
                    pdVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            cc2 cc2Var2 = cc2Var;
                            switch (b2) {
                                case 0:
                                    cc2Var2.c0(i2);
                                    return;
                                default:
                                    cc2Var2.a0(i2);
                                    return;
                            }
                        }
                    });
                    cc2Var.showDialog(pdVarArr[0]);
                    return;
                }
                return;
            default:
                pd pdVar2 = pdVarArr[0];
                if (pdVar2 != null) {
                    pdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            cc2 cc2Var2 = cc2Var;
                            switch (b2) {
                                case 0:
                                    cc2Var2.c0(i2);
                                    return;
                                default:
                                    cc2Var2.a0(i2);
                                    return;
                            }
                        }
                    });
                    cc2Var.showDialog(pdVarArr[0]);
                    return;
                }
                return;
        }
    }
}
