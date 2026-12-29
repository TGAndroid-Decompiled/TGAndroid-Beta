package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class et extends BroadcastReceiver {
    public final byte a;

    public et(byte b) {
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
                    pg4.N.b(new s9f(pg4.I(i), p, (byte) 17));
                }
                return;
            case 1:
                tuh.h(intent);
                return;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.x().P(MediaController.x().y0, true);
                    return;
                }
                return;
            case 3:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (z21.a) {
                        ug4.b("screen off");
                    }
                    ConnectionsManager.getInstance(t9f.w0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (z21.a) {
                        ug4.b("screen on");
                    }
                    ConnectionsManager.getInstance(t9f.w0).setAppPaused(false, true);
                    a.w = true;
                }
                ex7.e().k(297, new Object[0]);
                return;
            default:
                Utilities.d.b(new uua((byte) 1));
                return;
        }
    }
}
