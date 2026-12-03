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
        i7d i7dVar;
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                gw6.d0(i).H0(false, true, null);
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
                    oj7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.C1;
                a.F = true;
                a.H = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    yg7.s1(i).a4 = false;
                    return;
                }
                return;
            case 6:
                int i2 = NotificationRepeat.a;
                eu7.l0.c(new rt7(eu7.n(i), (byte) 1));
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
                    ue4.g(th, true);
                }
                if (P0 != null) {
                    Utilities.clearDir(P0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = yg7.e1().edit();
                    edit.putInt("lastLogsCheckTime", lka.G);
                    edit.apply();
                    return;
                }
                return;
            case 14:
                gw6.d0(i).D(5);
                return;
            case 15:
                String n = cq1.n(i, "/");
                b7d.y(n, b7d.b.keySet());
                b7d.y(n, b7d.c.keySet());
                b7d.y(n, b7d.d.keySet());
                return;
            default:
                b7d.y(i + "/", b7d.b.keySet());
                for (x6d x6dVar : b7d.a.values()) {
                    if (x6dVar.b == i && x6dVar.x.isEmpty() && (i7dVar = x6dVar.v) != null) {
                        i7dVar.n();
                        i7dVar.f = null;
                        i7dVar.h = 0;
                        i7dVar.j = 0;
                        i7dVar.k = false;
                    }
                }
                return;
        }
    }
}
