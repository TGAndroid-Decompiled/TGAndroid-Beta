package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.LaunchActivity;
public final class a76 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final LaunchActivity b;

    public a76(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                launchActivity.C1 = false;
                return;
            case 1:
                String str2 = LaunchActivity.I1;
                nm.i3(new q66(launchActivity, (byte) 1), 30000L);
                return;
            default:
                String str3 = LaunchActivity.I1;
                nm.i3(new q66(launchActivity, (byte) 0), 30000L);
                return;
        }
    }
}
