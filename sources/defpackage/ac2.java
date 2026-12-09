package defpackage;

import android.content.DialogInterface;
public final class ac2 implements Runnable {
    public final byte a;
    public final mc2 b;
    public final de[] c;
    public final int d;

    public ac2(mc2 mc2Var, de[] deVarArr, int i, byte b) {
        this.a = b;
        this.b = mc2Var;
        this.c = deVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        de[] deVarArr = this.c;
        final mc2 mc2Var = this.b;
        switch (b) {
            case 0:
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            mc2 mc2Var2 = mc2Var;
                            switch (b2) {
                                case 0:
                                    mc2Var2.c0(i2);
                                    return;
                                default:
                                    mc2Var2.a0(i2);
                                    return;
                            }
                        }
                    });
                    mc2Var.showDialog(deVarArr[0]);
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
                            mc2 mc2Var2 = mc2Var;
                            switch (b2) {
                                case 0:
                                    mc2Var2.c0(i2);
                                    return;
                                default:
                                    mc2Var2.a0(i2);
                                    return;
                            }
                        }
                    });
                    mc2Var.showDialog(deVarArr[0]);
                    return;
                }
                return;
        }
    }
}
