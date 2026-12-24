package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
public final class bza implements Runnable {
    public final byte a;
    public final ef[] b;
    public final int c;
    public final int d;

    public bza(ef[] efVarArr, int i, int i2, byte b) {
        this.a = b;
        this.b = efVarArr;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        final int i2 = this.c;
        ef[] efVarArr = this.b;
        switch (b) {
            case 0:
                ef efVar = efVarArr[0];
                if (efVar != null) {
                    efVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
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
                    efVarArr[0].show();
                    return;
                }
                return;
            default:
                ef efVar2 = efVarArr[0];
                if (efVar2 != null) {
                    efVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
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
                    efVarArr[0].show();
                    return;
                }
                return;
        }
    }
}
