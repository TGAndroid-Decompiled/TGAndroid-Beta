package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class ut extends BroadcastReceiver {
    public final byte a;

    public ut(byte b) {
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
                    ok4.N.b(new gwc((byte) 17, ok4.I(i), p));
                }
                return;
            case 1:
                ol6.h(intent);
                return;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.x().P(MediaController.x().y0, true);
                    return;
                }
                return;
            case 3:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (g41.a) {
                        tk4.b("screen off");
                    }
                    ConnectionsManager.getInstance(hwc.w0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (g41.a) {
                        tk4.b("screen on");
                    }
                    ConnectionsManager.getInstance(hwc.w0).setAppPaused(false, true);
                    a.w = true;
                }
                j38.e().k(297, new Object[0]);
                return;
            default:
                Utilities.d.b(new hz6((byte) 27));
                return;
        }
    }
}
