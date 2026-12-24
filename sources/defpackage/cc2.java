package defpackage;

import android.content.DialogInterface;
public final class cc2 implements Runnable {
    public final byte a;
    public final oc2 b;
    public final de[] c;
    public final int d;

    public cc2(oc2 oc2Var, de[] deVarArr, int i, byte b) {
        this.a = b;
        this.b = oc2Var;
        this.c = deVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        de[] deVarArr = this.c;
        final oc2 oc2Var = this.b;
        switch (b) {
            case 0:
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            oc2 oc2Var2 = oc2Var;
                            switch (b2) {
                                case 0:
                                    oc2Var2.c0(i2);
                                    return;
                                default:
                                    oc2Var2.a0(i2);
                                    return;
                            }
                        }
                    });
                    oc2Var.showDialog(deVarArr[0]);
                    return;
                }
                return;
            default:
                de deVar2 = deVarArr[0];
                if (deVar2 != null) {
                    deVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            oc2 oc2Var2 = oc2Var;
                            switch (b2) {
                                case 0:
                                    oc2Var2.c0(i2);
                                    return;
                                default:
                                    oc2Var2.a0(i2);
                                    return;
                            }
                        }
                    });
                    oc2Var.showDialog(deVarArr[0]);
                    return;
                }
                return;
        }
    }
}
