package defpackage;

import android.content.DialogInterface;
public final class db2 implements Runnable {
    public final byte a;
    public final pb2 b;
    public final hd[] c;
    public final int d;

    public db2(pb2 pb2Var, hd[] hdVarArr, int i, byte b) {
        this.a = b;
        this.b = pb2Var;
        this.c = hdVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        hd[] hdVarArr = this.c;
        final pb2 pb2Var = this.b;
        switch (b) {
            case 0:
                hd hdVar = hdVarArr[0];
                if (hdVar != null) {
                    hdVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            pb2 pb2Var2 = pb2Var;
                            switch (b2) {
                                case 0:
                                    pb2Var2.c0(i2);
                                    return;
                                default:
                                    pb2Var2.a0(i2);
                                    return;
                            }
                        }
                    });
                    pb2Var.showDialog(hdVarArr[0]);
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
                            pb2 pb2Var2 = pb2Var;
                            switch (b2) {
                                case 0:
                                    pb2Var2.c0(i2);
                                    return;
                                default:
                                    pb2Var2.a0(i2);
                                    return;
                            }
                        }
                    });
                    pb2Var.showDialog(hdVarArr[0]);
                    return;
                }
                return;
        }
    }
}
