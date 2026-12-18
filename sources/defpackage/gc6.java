package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.LaunchActivity;
public final class gc6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final LaunchActivity b;

    public gc6(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                launchActivity.A1 = false;
                return;
            case 1:
                String str2 = LaunchActivity.G1;
                cm.g3(new sb6(launchActivity, (byte) 3), 30000L);
                return;
            default:
                String str3 = LaunchActivity.G1;
                cm.g3(new sb6(launchActivity, (byte) 0), 30000L);
                return;
        }
    }
}
