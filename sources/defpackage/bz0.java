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
public final class bz0 implements Runnable {
    public final byte a;
    public final int b;

    public bz0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void run() {
        File R0;
        wod wodVar;
        byte b = this.a;
        boolean z = true;
        int i = this.b;
        switch (b) {
            case 0:
                x57.e0(i).I0(false, true, null);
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
                    et7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.J1;
                a.I = true;
                a.K = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    pq7.v1(i).f4 = false;
                    return;
                }
                return;
            case 6:
                j38.f(i).k(29, new Object[0]);
                return;
            case 7:
                int i2 = NotificationRepeat.a;
                h58.o0.b(new v48(h58.n(i), (byte) 1));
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
                    R0 = cn.R0();
                } catch (Throwable th) {
                    tk4.g(th, true);
                }
                if (R0 != null) {
                    Utilities.clearDir(R0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = pq7.f1().edit();
                    edit.putInt("lastLogsCheckTime", yxa.G);
                    edit.apply();
                    return;
                }
                return;
            case 15:
                x57.e0(i).E(5);
                return;
            case 16:
                boolean z2 = yxa.a;
                if (i != 1) {
                    z = false;
                }
                yxa.B0 = z;
                pq7.f1().edit().putBoolean("compactMode", yxa.B0).apply();
                l8c.j(false, false);
                j38.e().k(286, new Object[0]);
                return;
            case 17:
                String o = ds1.o(i, "/");
                ood.y(o, ood.b.keySet());
                ood.y(o, ood.c.keySet());
                ood.y(o, ood.d.keySet());
                return;
            default:
                ood.y(i + "/", ood.b.keySet());
                for (lod lodVar : ood.a.values()) {
                    if (lodVar.b == i && lodVar.x.isEmpty() && (wodVar = lodVar.v) != null) {
                        wodVar.n();
                        wodVar.f = null;
                        wodVar.h = 0;
                        wodVar.j = 0;
                        wodVar.k = false;
                    }
                }
                return;
        }
    }
}
