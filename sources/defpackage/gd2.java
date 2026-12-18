package defpackage;

import android.content.DialogInterface;
public final class gd2 implements Runnable {
    public final byte a;
    public final sd2 b;
    public final ee[] c;
    public final int d;

    public gd2(sd2 sd2Var, ee[] eeVarArr, int i, byte b) {
        this.a = b;
        this.b = sd2Var;
        this.c = eeVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ee[] eeVarArr = this.c;
        final sd2 sd2Var = this.b;
        switch (b) {
            case 0:
                ee eeVar = eeVarArr[0];
                if (eeVar != null) {
                    eeVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            sd2 sd2Var2 = sd2Var;
                            switch (b2) {
                                case 0:
                                    sd2Var2.j0(i2);
                                    return;
                                default:
                                    sd2Var2.h0(i2);
                                    return;
                            }
                        }
                    });
                    sd2Var.showDialog(eeVarArr[0]);
                    return;
                }
                return;
            default:
                ee eeVar2 = eeVarArr[0];
                if (eeVar2 != null) {
                    eeVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            sd2 sd2Var2 = sd2Var;
                            switch (b2) {
                                case 0:
                                    sd2Var2.j0(i2);
                                    return;
                                default:
                                    sd2Var2.h0(i2);
                                    return;
                            }
                        }
                    });
                    sd2Var.showDialog(eeVarArr[0]);
                    return;
                }
                return;
        }
    }
}
