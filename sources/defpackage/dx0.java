package defpackage;

import android.content.SharedPreferences;
import java.io.File;
import org.telegram.messenger.NotificationRepeat;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;
public final class dx0 implements Runnable {
    public final byte a;
    public final int b;

    public dx0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void run() {
        File P0;
        j7d j7dVar;
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                hw6.d0(i).H0(false, true, null);
                return;
            case 1:
                ConnectionsManager.lambda$onUpdate$13(i);
                return;
            case 2:
                ConnectionsManager.lambda$onSessionCreated$14(i);
                return;
            case 3:
                ConnectionsManager.lambda$onLogout$16(i);
                return;
            case 4:
                try {
                    pj7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.C1;
                a.F = true;
                a.H = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    zg7.s1(i).a4 = false;
                    return;
                }
                return;
            case 6:
                int i2 = NotificationRepeat.a;
                fu7.l0.c(new st7(fu7.n(i), (byte) 1));
                return;
            case 7:
                OpusDred.lambda$prefetch$5(i);
                return;
            case 8:
                OpusDred.lambda$prefetch$6(i);
                return;
            case 9:
                OpusDred.download(i);
                return;
            case 10:
                OpusDred.lambda$prefetch$3(i);
                return;
            case 11:
                PushListenerController.lambda$processRemoteMessage$3(i);
                return;
            case 12:
                PushListenerController.lambda$processRemoteMessage$4(i);
                return;
            case 13:
                long j = i - 864000;
                try {
                    P0 = ol.P0();
                } catch (Throwable th) {
                    ve4.g(th, true);
                }
                if (P0 != null) {
                    Utilities.clearDir(P0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = zg7.e1().edit();
                    edit.putInt("lastLogsCheckTime", mka.G);
                    edit.apply();
                    return;
                }
                return;
            case 14:
                hw6.d0(i).D(5);
                return;
            case 15:
                String n = cq1.n(i, "/");
                c7d.y(n, c7d.b.keySet());
                c7d.y(n, c7d.c.keySet());
                c7d.y(n, c7d.d.keySet());
                return;
            default:
                c7d.y(i + "/", c7d.b.keySet());
                for (y6d y6dVar : c7d.a.values()) {
                    if (y6dVar.b == i && y6dVar.x.isEmpty() && (j7dVar = y6dVar.v) != null) {
                        j7dVar.n();
                        j7dVar.f = null;
                        j7dVar.h = 0;
                        j7dVar.j = 0;
                        j7dVar.k = false;
                    }
                }
                return;
        }
    }
}
