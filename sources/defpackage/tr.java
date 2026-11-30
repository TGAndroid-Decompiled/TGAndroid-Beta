package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class tr extends BroadcastReceiver {
    public final byte a;

    public tr(byte b) {
        this.a = b;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        switch (this.a) {
            case 0:
                try {
                    a.c = a.e.getActiveNetworkInfo();
                } catch (Throwable unused) {
                }
                boolean p = a.p();
                for (int i = 0; i < 4; i++) {
                    ConnectionsManager.getInstance(i).checkConnection();
                    tc4.K.c(new odc((byte) 17, tc4.H(i), p));
                }
                return;
            case 1:
                l96.h(intent);
                return;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.z().V(MediaController.z().v0, true);
                    return;
                }
                return;
            default:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (g11.a) {
                        yc4.b("screen off");
                    }
                    ConnectionsManager.getInstance(pdc.t0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (g11.a) {
                        yc4.b("screen on");
                    }
                    ConnectionsManager.getInstance(pdc.t0).setAppPaused(false, true);
                    a.w = true;
                }
                ep7.e().k(291, new Object[0]);
                return;
        }
    }
}
