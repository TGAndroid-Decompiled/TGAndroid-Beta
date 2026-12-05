package defpackage;

import android.content.DialogInterface;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.LaunchActivity;
public final class cp1 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final boolean[] b;

    public cp1(boolean[] zArr, byte b) {
        this.a = b;
        this.b = zArr;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                zArr[0] = true;
                return;
            case 1:
                String str = LaunchActivity.C1;
                zArr[0] = true;
                return;
            case 2:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                zArr[0] = true;
                return;
            case 3:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                zArr[0] = true;
                return;
            default:
                zArr[0] = true;
                return;
        }
    }
}
