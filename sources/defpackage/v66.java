package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.LaunchActivity;
public final class v66 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final LaunchActivity b;

    public v66(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                launchActivity.x1 = false;
                return;
            case 1:
                String str2 = LaunchActivity.D1;
                bm.g3(new i66(launchActivity, (byte) 3), 30000L);
                return;
            default:
                String str3 = LaunchActivity.D1;
                bm.g3(new i66(launchActivity, (byte) 0), 30000L);
                return;
        }
    }
}
