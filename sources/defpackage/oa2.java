package defpackage;

import android.content.DialogInterface;
public final class oa2 implements Runnable {
    public final byte a;
    public final wa2 b;
    public final bf[] c;
    public final int d;

    public oa2(wa2 wa2Var, bf[] bfVarArr, int i, byte b) {
        this.a = b;
        this.b = wa2Var;
        this.c = bfVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        bf[] bfVarArr = this.c;
        final wa2 wa2Var = this.b;
        switch (b) {
            case 0:
                bf bfVar = bfVarArr[0];
                if (bfVar != null) {
                    bfVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            wa2 wa2Var2 = wa2Var;
                            switch (b2) {
                                case 0:
                                    wa2Var2.j0(i2);
                                    return;
                                default:
                                    wa2Var2.f0(i2);
                                    return;
                            }
                        }
                    });
                    wa2Var.showDialog(bfVarArr[0]);
                    return;
                }
                return;
            default:
                bf bfVar2 = bfVarArr[0];
                if (bfVar2 != null) {
                    bfVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            wa2 wa2Var2 = wa2Var;
                            switch (b2) {
                                case 0:
                                    wa2Var2.j0(i2);
                                    return;
                                default:
                                    wa2Var2.f0(i2);
                                    return;
                            }
                        }
                    });
                    wa2Var.showDialog(bfVarArr[0]);
                    return;
                }
                return;
        }
    }
}
