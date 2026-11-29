package defpackage;

import android.content.DialogInterface;
public final class fb2 implements Runnable {
    public final byte a;
    public final rb2 b;
    public final ie[] c;
    public final int d;

    public fb2(rb2 rb2Var, ie[] ieVarArr, int i, byte b) {
        this.a = b;
        this.b = rb2Var;
        this.c = ieVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ie[] ieVarArr = this.c;
        final rb2 rb2Var = this.b;
        switch (b) {
            case 0:
                ie ieVar = ieVarArr[0];
                if (ieVar != null) {
                    ieVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            rb2 rb2Var2 = rb2Var;
                            switch (b2) {
                                case 0:
                                    rb2Var2.c0(i2);
                                    return;
                                default:
                                    rb2Var2.a0(i2);
                                    return;
                            }
                        }
                    });
                    rb2Var.showDialog(ieVarArr[0]);
                    return;
                }
                return;
            default:
                ie ieVar2 = ieVarArr[0];
                if (ieVar2 != null) {
                    ieVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            rb2 rb2Var2 = rb2Var;
                            switch (b2) {
                                case 0:
                                    rb2Var2.c0(i2);
                                    return;
                                default:
                                    rb2Var2.a0(i2);
                                    return;
                            }
                        }
                    });
                    rb2Var.showDialog(ieVarArr[0]);
                    return;
                }
                return;
        }
    }
}
