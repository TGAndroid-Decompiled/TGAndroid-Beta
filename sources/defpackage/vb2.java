package defpackage;

import android.content.DialogInterface;
public final class vb2 implements Runnable {
    public final byte a;
    public final hc2 b;
    public final wd[] c;
    public final int d;

    public vb2(hc2 hc2Var, wd[] wdVarArr, int i, byte b) {
        this.a = b;
        this.b = hc2Var;
        this.c = wdVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        wd[] wdVarArr = this.c;
        final hc2 hc2Var = this.b;
        switch (b) {
            case 0:
                wd wdVar = wdVarArr[0];
                if (wdVar != null) {
                    wdVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            hc2 hc2Var2 = hc2Var;
                            switch (b2) {
                                case 0:
                                    hc2Var2.c0(i2);
                                    return;
                                default:
                                    hc2Var2.a0(i2);
                                    return;
                            }
                        }
                    });
                    hc2Var.showDialog(wdVarArr[0]);
                    return;
                }
                return;
            default:
                wd wdVar2 = wdVarArr[0];
                if (wdVar2 != null) {
                    wdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            hc2 hc2Var2 = hc2Var;
                            switch (b2) {
                                case 0:
                                    hc2Var2.c0(i2);
                                    return;
                                default:
                                    hc2Var2.a0(i2);
                                    return;
                            }
                        }
                    });
                    hc2Var.showDialog(wdVarArr[0]);
                    return;
                }
                return;
        }
    }
}
