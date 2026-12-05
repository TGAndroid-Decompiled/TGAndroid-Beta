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
public final class ex0 implements Runnable {
    public final byte a;
    public final int b;

    public ex0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void run() {
        File P0;
        z8d z8dVar;
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                sw6.d0(i).H0(false, true, null);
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
                    ak7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.C1;
                a.F = true;
                a.H = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    kh7.s1(i).c4 = false;
                    return;
                }
                return;
            case 6:
                rt7.f(i).k(29, new Object[0]);
                return;
            case 7:
                int i2 = NotificationRepeat.a;
                qv7.l0.b(new dv7(qv7.n(i), (byte) 1));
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
                    P0 = pl.P0();
                } catch (Throwable th) {
                    ef4.g(th, true);
                }
                if (P0 != null) {
                    Utilities.clearDir(P0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = kh7.e1().edit();
                    edit.putInt("lastLogsCheckTime", tla.G);
                    edit.apply();
                    return;
                }
                return;
            case 15:
                sw6.d0(i).D(5);
                return;
            case 16:
                String o = cq1.o(i, "/");
                t8d.y(o, t8d.b.keySet());
                t8d.y(o, t8d.c.keySet());
                t8d.y(o, t8d.d.keySet());
                return;
            default:
                t8d.y(i + "/", t8d.b.keySet());
                for (q8d q8dVar : t8d.a.values()) {
                    if (q8dVar.b == i && q8dVar.x.isEmpty() && (z8dVar = q8dVar.v) != null) {
                        z8dVar.n();
                        z8dVar.f = null;
                        z8dVar.h = 0;
                        z8dVar.j = 0;
                        z8dVar.k = false;
                    }
                }
                return;
        }
    }
}
