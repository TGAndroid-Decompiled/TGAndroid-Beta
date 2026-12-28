package defpackage;

import android.content.DialogInterface;
public final class vb2 implements Runnable {
    public final byte a;
    public final dc2 b;
    public final ze[] c;
    public final int d;

    public vb2(dc2 dc2Var, ze[] zeVarArr, int i, byte b) {
        this.a = b;
        this.b = dc2Var;
        this.c = zeVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ze[] zeVarArr = this.c;
        final dc2 dc2Var = this.b;
        switch (b) {
            case 0:
                ze zeVar = zeVarArr[0];
                if (zeVar != null) {
                    zeVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            dc2 dc2Var2 = dc2Var;
                            switch (b2) {
                                case 0:
                                    dc2Var2.k0(i2);
                                    return;
                                default:
                                    dc2Var2.i0(i2);
                                    return;
                            }
                        }
                    });
                    dc2Var.showDialog(zeVarArr[0]);
                    return;
                }
                return;
            default:
                ze zeVar2 = zeVarArr[0];
                if (zeVar2 != null) {
                    zeVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            dc2 dc2Var2 = dc2Var;
                            switch (b2) {
                                case 0:
                                    dc2Var2.k0(i2);
                                    return;
                                default:
                                    dc2Var2.i0(i2);
                                    return;
                            }
                        }
                    });
                    dc2Var.showDialog(zeVarArr[0]);
                    return;
                }
                return;
        }
    }
}
