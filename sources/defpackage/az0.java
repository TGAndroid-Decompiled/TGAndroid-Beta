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
public final class az0 implements Runnable {
    public final byte a;
    public final int b;

    public az0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void run() {
        File R0;
        mnd mndVar;
        byte b = this.a;
        boolean z = true;
        int i = this.b;
        switch (b) {
            case 0:
                i57.e0(i).I0(false, true, null);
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
                    qs7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.I1;
                a.I = true;
                a.K = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    cq7.w1(i).f4 = false;
                    return;
                }
                return;
            case 6:
                v28.f(i).k(29, new Object[0]);
                return;
            case 7:
                int i2 = NotificationRepeat.a;
                t48.o0.b(new h48(t48.n(i), (byte) 1));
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
                    rk4.g(th, true);
                }
                if (R0 != null) {
                    Utilities.clearDir(R0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = cq7.g1().edit();
                    edit.putInt("lastLogsCheckTime", xwa.G);
                    edit.apply();
                    return;
                }
                return;
            case 15:
                i57.e0(i).E(5);
                return;
            case 16:
                boolean z2 = xwa.a;
                if (i != 1) {
                    z = false;
                }
                xwa.B0 = z;
                cq7.g1().edit().putBoolean("compactMode", xwa.B0).apply();
                d7c.j(false, false);
                v28.e().k(286, new Object[0]);
                return;
            case 17:
                String o = bs1.o(i, "/");
                gnd.y(o, gnd.b.keySet());
                gnd.y(o, gnd.c.keySet());
                gnd.y(o, gnd.d.keySet());
                return;
            default:
                gnd.y(i + "/", gnd.b.keySet());
                for (dnd dndVar : gnd.a.values()) {
                    if (dndVar.b == i && dndVar.x.isEmpty() && (mndVar = dndVar.v) != null) {
                        mndVar.n();
                        mndVar.f = null;
                        mndVar.h = 0;
                        mndVar.j = 0;
                        mndVar.k = false;
                    }
                }
                return;
        }
    }
}
