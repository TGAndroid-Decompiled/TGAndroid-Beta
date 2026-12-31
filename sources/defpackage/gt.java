package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class gt extends BroadcastReceiver {
    public final byte a;

    public gt(byte b) {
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
                    le4.N.b(new yhf(le4.I(i), p, (byte) 17));
                }
                return;
            case 1:
                a3i.h(intent);
                return;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.x().P(MediaController.x().y0, true);
                    return;
                }
                return;
            case 3:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (n21.a) {
                        qe4.b("screen off");
                    }
                    ConnectionsManager.getInstance(zhf.w0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (n21.a) {
                        qe4.b("screen on");
                    }
                    ConnectionsManager.getInstance(zhf.w0).setAppPaused(false, true);
                    a.w = true;
                }
                ws7.e().k(297, new Object[0]);
                return;
            default:
                Utilities.d.b(new doa((byte) 1));
                return;
        }
    }
}
