package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class sr extends BroadcastReceiver {
    public final byte a;

    public sr(byte b) {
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
                    ud4.K.c(new cgc((byte) 17, ud4.H(i), p));
                }
                return;
            case 1:
                mb6.h(intent);
                return;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.z().U(MediaController.z().v0, true);
                    return;
                }
                return;
            default:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (r11.a) {
                        zd4.b("screen off");
                    }
                    ConnectionsManager.getInstance(dgc.t0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (r11.a) {
                        zd4.b("screen on");
                    }
                    ConnectionsManager.getInstance(dgc.t0).setAppPaused(false, true);
                    a.w = true;
                }
                or7.e().k(291, new Object[0]);
                return;
        }
    }
}
