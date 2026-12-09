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
public final class ox0 implements Runnable {
    public final byte a;
    public final int b;

    public ox0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void run() {
        File Q0;
        y9d y9dVar;
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                dy6.d0(i).H0(false, true, null);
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
                    ml7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.C1;
                a.F = true;
                a.H = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    xi7.s1(i).c4 = false;
                    return;
                }
                return;
            case 6:
                dv7.f(i).k(29, new Object[0]);
                return;
            case 7:
                int i2 = NotificationRepeat.a;
                cx7.l0.b(new pw7(cx7.n(i), (byte) 1));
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
                    Q0 = bm.Q0();
                } catch (Throwable th) {
                    mf4.g(th, true);
                }
                if (Q0 != null) {
                    Utilities.clearDir(Q0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = xi7.e1().edit();
                    edit.putInt("lastLogsCheckTime", bna.H);
                    edit.apply();
                    return;
                }
                return;
            case 15:
                dy6.d0(i).D(5);
                return;
            case 16:
                String p = nq1.p(i, "/");
                s9d.y(p, s9d.b.keySet());
                s9d.y(p, s9d.c.keySet());
                s9d.y(p, s9d.d.keySet());
                return;
            default:
                s9d.y(i + "/", s9d.b.keySet());
                for (p9d p9dVar : s9d.a.values()) {
                    if (p9dVar.b == i && p9dVar.x.isEmpty() && (y9dVar = p9dVar.v) != null) {
                        y9dVar.n();
                        y9dVar.f = null;
                        y9dVar.h = 0;
                        y9dVar.j = 0;
                        y9dVar.k = false;
                    }
                }
                return;
        }
    }
}
