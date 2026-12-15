package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class ss extends BroadcastReceiver {
    public final byte a;

    public ss(byte b) {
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
                    xf4.K.b(new glc((byte) 17, xf4.H(i), p));
                }
                return;
            case 1:
                bf6.h(intent);
                return;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.y().P(MediaController.y().v0, true);
                    return;
                }
                return;
            case 3:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (o21.a) {
                        cg4.b("screen off");
                    }
                    ConnectionsManager.getInstance(ilc.t0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (o21.a) {
                        cg4.b("screen on");
                    }
                    ConnectionsManager.getInstance(ilc.t0).setAppPaused(false, true);
                    a.w = true;
                }
                uv7.e().k(293, new Object[0]);
                return;
            default:
                Utilities.d.b(new nn6((byte) 29));
                return;
        }
    }
}
