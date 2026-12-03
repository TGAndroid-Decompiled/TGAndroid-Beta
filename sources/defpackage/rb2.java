package defpackage;

import android.content.DialogInterface;
public final class rb2 implements Runnable {
    public final byte a;
    public final dc2 b;
    public final qd[] c;
    public final int d;

    public rb2(dc2 dc2Var, qd[] qdVarArr, int i, byte b) {
        this.a = b;
        this.b = dc2Var;
        this.c = qdVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        qd[] qdVarArr = this.c;
        final dc2 dc2Var = this.b;
        switch (b) {
            case 0:
                qd qdVar = qdVarArr[0];
                if (qdVar != null) {
                    qdVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            dc2 dc2Var2 = dc2Var;
                            switch (b2) {
                                case 0:
                                    dc2Var2.c0(i2);
                                    return;
                                default:
                                    dc2Var2.a0(i2);
                                    return;
                            }
                        }
                    });
                    dc2Var.showDialog(qdVarArr[0]);
                    return;
                }
                return;
            default:
                qd qdVar2 = qdVarArr[0];
                if (qdVar2 != null) {
                    qdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            dc2 dc2Var2 = dc2Var;
                            switch (b2) {
                                case 0:
                                    dc2Var2.c0(i2);
                                    return;
                                default:
                                    dc2Var2.a0(i2);
                                    return;
                            }
                        }
                    });
                    dc2Var.showDialog(qdVarArr[0]);
                    return;
                }
                return;
        }
    }
}
