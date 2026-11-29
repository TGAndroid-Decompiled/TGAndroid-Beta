package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
public final class sia implements Runnable {
    public final byte a;
    public final ie[] b;
    public final int c;
    public final int d;

    public sia(ie[] ieVarArr, int i, int i2, byte b) {
        this.a = b;
        this.b = ieVarArr;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        final int i2 = this.c;
        ie[] ieVarArr = this.b;
        switch (b) {
            case 0:
                ie ieVar = ieVarArr[0];
                if (ieVar != null) {
                    ieVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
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
                    ieVarArr[0].show();
                    return;
                }
                return;
            default:
                ie ieVar2 = ieVarArr[0];
                if (ieVar2 != null) {
                    ieVar2.setOnCancelListener(new DialogInterface.OnCancelListener() {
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
                    ieVarArr[0].show();
                    return;
                }
                return;
        }
    }
}
