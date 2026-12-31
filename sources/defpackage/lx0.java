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
public final class lx0 implements Runnable {
    public final byte a;
    public final int b;

    public lx0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void run() {
        File R0;
        w9g w9gVar;
        byte b = this.a;
        boolean z = true;
        int i = this.b;
        switch (b) {
            case 0:
                cw6.e0(i).I0(false, true, null);
                return;
            case 1:
                ConnectionsManager.lambda$onUpdate$12(i);
                return;
            case 2:
                ConnectionsManager.lambda$onSessionCreated$13(i);
                return;
            case 3:
                ConnectionsManager.lambda$onLogout$15(i);
                return;
            case 4:
                try {
                    wi7.c0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.I1;
                a.I = true;
                a.K = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    gg7.w1(i).f4 = false;
                    return;
                }
                return;
            case 6:
                ws7.f(i).k(29, new Object[0]);
                return;
            case 7:
                int i2 = NotificationRepeat.a;
                vu7.o0.b(new ju7(vu7.o(i), (byte) 1));
                return;
            case 8:
                OpusDred.lambda$prefetch$5(i);
                return;
            case 9:
                OpusDred.lambda$prefetch$6(i);
                return;
            case 10:
                OpusDred.download(i);
                return;
            case 11:
                OpusDred.lambda$prefetch$3(i);
                return;
            case 12:
                PushListenerController.lambda$processRemoteMessage$3(i);
                return;
            case 13:
                PushListenerController.lambda$processRemoteMessage$4(i);
                return;
            case 14:
                long j = i - 864000;
                try {
                    R0 = pm.R0();
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
                if (R0 != null) {
                    Utilities.clearDir(R0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = gg7.g1().edit();
                    edit.putInt("lastLogsCheckTime", oia.G);
                    edit.apply();
                    return;
                }
                return;
            case 15:
                cw6.e0(i).E(5);
                return;
            case 16:
                boolean z2 = oia.a;
                if (i != 1) {
                    z = false;
                }
                oia.B0 = z;
                gg7.g1().edit().putBoolean("compactMode", oia.B0).apply();
                ave.j(false, false);
                ws7.e().k(286, new Object[0]);
                return;
            case 17:
                String o = vp1.o(i, "/");
                q9g.y(o, q9g.b.keySet());
                q9g.y(o, q9g.c.keySet());
                q9g.y(o, q9g.d.keySet());
                return;
            default:
                q9g.y(i + "/", q9g.b.keySet());
                for (n9g n9gVar : q9g.a.values()) {
                    if (n9gVar.b == i && n9gVar.x.isEmpty() && (w9gVar = n9gVar.v) != null) {
                        w9gVar.n();
                        w9gVar.f = null;
                        w9gVar.h = 0;
                        w9gVar.j = 0;
                        w9gVar.k = false;
                    }
                }
                return;
        }
    }
}
