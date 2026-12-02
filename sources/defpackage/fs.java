package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class fs extends BroadcastReceiver {
    public final byte a;

    public fs(byte b) {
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
                    qe4.K.c(new xgc((byte) 17, qe4.H(i), p));
                }
                return;
            case 1:
                gc6.h(intent);
                return;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.y().T(MediaController.y().v0, true);
                    return;
                }
                return;
            default:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (d21.a) {
                        ve4.b("screen off");
                    }
                    ConnectionsManager.getInstance(ygc.t0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (d21.a) {
                        ve4.b("screen on");
                    }
                    ConnectionsManager.getInstance(ygc.t0).setAppPaused(false, true);
                    a.w = true;
                }
                es7.e().k(291, new Object[0]);
                return;
        }
    }
}
