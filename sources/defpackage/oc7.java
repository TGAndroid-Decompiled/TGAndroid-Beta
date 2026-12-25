package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.JniCommon;
public final class oc7 implements Runnable {
    public final byte a;
    public final long b;

    public oc7(byte b, long j) {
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
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(wx1.oa(j));
                    return;
                }
                return;
            case 2:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(wx1.oa(j));
                    return;
                }
                return;
            case 3:
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", j);
                    bundle.putBoolean("my_profile", true);
                    bundle.putBoolean("open_gifts", true);
                    T3.presentFragment(new ProfileActivity(bundle, null));
                    return;
                }
                return;
            default:
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    T4.presentFragment(wx1.oa(j));
                    return;
                }
                return;
        }
    }
}
