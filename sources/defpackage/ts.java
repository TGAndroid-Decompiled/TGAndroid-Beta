package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class ts extends BroadcastReceiver {
    public final byte a;

    public ts(byte b) {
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
                    ad4.K.c(new zdc((byte) 17, ad4.G(i), p));
                }
                return;
            case 1:
                ga6.h(intent);
                return;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.z().U(MediaController.z().v0, true);
                    return;
                }
                return;
            default:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (f21.a) {
                        fd4.b("screen off");
                    }
                    ConnectionsManager.getInstance(aec.t0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (f21.a) {
                        fd4.b("screen on");
                    }
                    ConnectionsManager.getInstance(aec.t0).setAppPaused(false, true);
                    a.w = true;
                }
                op7.e().k(291, new Object[0]);
                return;
        }
    }
}
