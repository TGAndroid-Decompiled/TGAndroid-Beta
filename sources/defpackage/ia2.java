package defpackage;

import android.content.DialogInterface;
public final class ia2 implements Runnable {
    public final byte a;
    public final ua2 b;
    public final hd[] c;
    public final int d;

    public ia2(ua2 ua2Var, hd[] hdVarArr, int i, byte b) {
        this.a = b;
        this.b = ua2Var;
        this.c = hdVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        hd[] hdVarArr = this.c;
        final ua2 ua2Var = this.b;
        switch (b) {
            case 0:
                hd hdVar = hdVarArr[0];
                if (hdVar != null) {
                    hdVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            ua2 ua2Var2 = ua2Var;
                            switch (b2) {
                                case 0:
                                    ua2Var2.a0(i2);
                                    return;
                                default:
                                    ua2Var2.Y(i2);
                                    return;
                            }
                        }
                    });
                    ua2Var.showDialog(hdVarArr[0]);
                    return;
                }
                return;
            default:
                hd hdVar2 = hdVarArr[0];
                if (hdVar2 != null) {
                    hdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            ua2 ua2Var2 = ua2Var;
                            switch (b2) {
                                case 0:
                                    ua2Var2.a0(i2);
                                    return;
                                default:
                                    ua2Var2.Y(i2);
                                    return;
                            }
                        }
                    });
                    ua2Var.showDialog(hdVarArr[0]);
                    return;
                }
                return;
        }
    }
}
