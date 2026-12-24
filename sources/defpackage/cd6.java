package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.LaunchActivity;
public final class cd6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final LaunchActivity b;

    public cd6(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.J1;
                launchActivity.D1 = false;
                return;
            case 1:
                String str2 = LaunchActivity.J1;
                cn.h3(new zc6(launchActivity, (byte) 0), 30000L);
                return;
            default:
                String str3 = LaunchActivity.J1;
                cn.h3(new zc6(launchActivity, (byte) 1), 30000L);
                return;
        }
    }
}
