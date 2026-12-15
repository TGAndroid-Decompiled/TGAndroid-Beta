package defpackage;

import android.content.DialogInterface;
public final class dc2 implements Runnable {
    public final byte a;
    public final pc2 b;
    public final de[] c;
    public final int d;

    public dc2(pc2 pc2Var, de[] deVarArr, int i, byte b) {
        this.a = b;
        this.b = pc2Var;
        this.c = deVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        de[] deVarArr = this.c;
        final pc2 pc2Var = this.b;
        switch (b) {
            case 0:
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            pc2 pc2Var2 = pc2Var;
                            switch (b2) {
                                case 0:
                                    pc2Var2.d0(i2);
                                    return;
                                default:
                                    pc2Var2.b0(i2);
                                    return;
                            }
                        }
                    });
                    pc2Var.showDialog(deVarArr[0]);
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
                            pc2 pc2Var2 = pc2Var;
                            switch (b2) {
                                case 0:
                                    pc2Var2.d0(i2);
                                    return;
                                default:
                                    pc2Var2.b0(i2);
                                    return;
                            }
                        }
                    });
                    pc2Var.showDialog(deVarArr[0]);
                    return;
                }
                return;
        }
    }
}
