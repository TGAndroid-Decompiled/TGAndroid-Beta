package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
public final class cqa implements Runnable {
    public final byte a;
    public final ze[] b;
    public final int c;
    public final int d;

    public cqa(ze[] zeVarArr, int i, int i2, byte b) {
        this.a = b;
        this.b = zeVarArr;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        final int i2 = this.c;
        ze[] zeVarArr = this.b;
        switch (b) {
            case 0:
                ze zeVar = zeVarArr[0];
                if (zeVar != null) {
                    zeVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            switch (r3) {
                                case 0:
                                    ConnectionsManager.getInstance(i2).cancelRequest(i, true);
                                    return;
                                default:
                                    ConnectionsManager.getInstance(i2).cancelRequest(i, true);
                                    return;
                            }
                        }
                    });
                    zeVarArr[0].show();
                    return;
                }
                return;
            default:
                ze zeVar2 = zeVarArr[0];
                if (zeVar2 != null) {
                    zeVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        @Override
                        public final void onCancel(DialogInterface dialogInterface) {
                            switch (r3) {
                                case 0:
                                    ConnectionsManager.getInstance(i2).cancelRequest(i, true);
                                    return;
                                default:
                                    ConnectionsManager.getInstance(i2).cancelRequest(i, true);
                                    return;
                            }
                        }
                    });
                    zeVarArr[0].show();
                    return;
                }
                return;
        }
    }
}
