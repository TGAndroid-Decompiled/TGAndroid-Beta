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
public final class rw0 implements Runnable {
    public final byte a;
    public final int b;

    public rw0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void run() {
        File P0;
        g6d g6dVar;
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                nv6.d0(i).H0(false, true, null);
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
                    ui7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.C1;
                a.F = true;
                a.H = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    fg7.s1(i).a4 = false;
                    return;
                }
                return;
            case 6:
                int i2 = NotificationRepeat.a;
                lt7.l0.c(new ys7(lt7.n(i), (byte) 1));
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
                    P0 = gl.P0();
                } catch (Throwable th) {
                    zd4.g(th, true);
                }
                if (P0 != null) {
                    Utilities.clearDir(P0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    edit.putInt("lastLogsCheckTime", sja.H);
                    edit.apply();
                    return;
                }
                return;
            case 14:
                nv6.d0(i).D(5);
                return;
            case 15:
                String n = pp1.n(i, "/");
                a6d.y(n, a6d.b.keySet());
                a6d.y(n, a6d.c.keySet());
                a6d.y(n, a6d.d.keySet());
                return;
            default:
                a6d.y(i + "/", a6d.b.keySet());
                for (x5d x5dVar : a6d.a.values()) {
                    if (x5dVar.b == i && x5dVar.x.isEmpty() && (g6dVar = x5dVar.v) != null) {
                        g6dVar.n();
                        g6dVar.f = null;
                        g6dVar.h = 0;
                        g6dVar.j = 0;
                        g6dVar.k = false;
                    }
                }
                return;
        }
    }
}
