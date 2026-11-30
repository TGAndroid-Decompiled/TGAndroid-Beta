package defpackage;

import android.content.DialogInterface;
public final class ja2 implements Runnable {
    public final byte a;
    public final va2 b;
    public final id[] c;
    public final int d;

    public ja2(va2 va2Var, id[] idVarArr, int i, byte b) {
        this.a = b;
        this.b = va2Var;
        this.c = idVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        id[] idVarArr = this.c;
        final va2 va2Var = this.b;
        switch (b) {
            case 0:
                id idVar = idVarArr[0];
                if (idVar != null) {
                    idVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            va2 va2Var2 = va2Var;
                            switch (b2) {
                                case 0:
                                    va2Var2.b0(i2);
                                    return;
                                default:
                                    va2Var2.Z(i2);
                                    return;
                            }
                        }
                    });
                    va2Var.showDialog(idVarArr[0]);
                    return;
                }
                return;
            default:
                id idVar2 = idVarArr[0];
                if (idVar2 != null) {
                    idVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            va2 va2Var2 = va2Var;
                            switch (b2) {
                                case 0:
                                    va2Var2.b0(i2);
                                    return;
                                default:
                                    va2Var2.Z(i2);
                                    return;
                            }
                        }
                    });
                    va2Var.showDialog(idVarArr[0]);
                    return;
                }
                return;
        }
    }
}
