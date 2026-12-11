package defpackage;

import android.content.DialogInterface;
public final class ho1 implements Runnable {
    public final byte a;
    public final hw1 b;
    public final ce[] c;
    public final int d;

    public ho1(hw1 hw1Var, ce[] ceVarArr, int i, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = ceVarArr;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ce[] ceVarArr = this.c;
        final hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                ce ceVar = ceVarArr[0];
                if (ceVar != null) {
                    ceVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            hw1 hw1Var2 = hw1Var;
                            switch (b2) {
                                case 0:
                                    hw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    hw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    hw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    hw1Var.showDialog(ceVarArr[0]);
                    return;
                }
                return;
            case 1:
                ce ceVar2 = ceVarArr[0];
                if (ceVar2 != null) {
                    ceVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            hw1 hw1Var2 = hw1Var;
                            switch (b2) {
                                case 0:
                                    hw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    hw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    hw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    hw1Var.showDialog(ceVarArr[0]);
                    return;
                }
                return;
            default:
                ce ceVar3 = ceVarArr[0];
                if (ceVar3 != null) {
                    ceVar3.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b2 = r3;
                            int i2 = i;
                            hw1 hw1Var2 = hw1Var;
                            switch (b2) {
                                case 0:
                                    hw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                case 1:
                                    hw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                                default:
                                    hw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    return;
                            }
                        }
                    });
                    hw1Var.showDialog(ceVarArr[0]);
                    return;
                }
                return;
        }
    }
}
