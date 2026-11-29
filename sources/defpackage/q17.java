package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.JniCommon;
public final class q17 implements Runnable {
    public final byte a;
    public final long b;

    public q17(byte b, long j) {
        this.a = b;
        this.b = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.b;
        switch (b) {
            case 0:
                JniCommon.nativeReleaseRef(j);
                return;
            case 1:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(zv1.ha(j));
                    return;
                }
                return;
            case 2:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(zv1.ha(j));
                    return;
                }
                return;
            case 3:
                gh8.d.remove(Long.valueOf(j));
                return;
            case 4:
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", j);
                    bundle.putBoolean("my_profile", true);
                    bundle.putBoolean("open_gifts", true);
                    S3.presentFragment(new ProfileActivity(bundle, null));
                    return;
                }
                return;
            default:
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    S4.presentFragment(zv1.ha(j));
                    return;
                }
                return;
        }
    }
}
