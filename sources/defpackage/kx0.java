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
public final class kx0 implements Runnable {
    public final byte a;
    public final int b;

    public kx0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void run() {
        File R0;
        boolean z;
        ffd ffdVar;
        byte b = this.a;
        boolean z2 = true;
        int i = this.b;
        switch (b) {
            case 0:
                uz6.e0(i).I0(false, true, null);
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
                    en7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.G1;
                a.F = true;
                a.H = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    pk7.u1(i).c4 = false;
                    return;
                }
                return;
            case 6:
                xw7.f(i).k(29, new Object[0]);
                return;
            case 7:
                int i2 = NotificationRepeat.a;
                vy7.l0.b(new jy7(vy7.n(i), (byte) 1));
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
                    R0 = bm.R0();
                } catch (Throwable th) {
                    zf4.g(th, true);
                }
                if (R0 != null) {
                    Utilities.clearDir(R0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = pk7.e1().edit();
                    edit.putInt("lastLogsCheckTime", hqa.G);
                    edit.apply();
                    return;
                }
                return;
            case 15:
                uz6.e0(i).E(5);
                return;
            case 16:
                boolean z3 = hqa.a;
                if (i == 1) {
                    z = true;
                } else {
                    z = false;
                }
                hqa.B0 = z;
                if (i != 2) {
                    z2 = false;
                }
                hqa.E0 = z2;
                pk7.e1().edit().putBoolean("compactMode", hqa.B0).putBoolean("agentBubbles", hqa.E0).apply();
                p0c.j(false, false);
                xw7.e().k(285, new Object[0]);
                return;
            case 17:
                String q = xr1.q(i, "/");
                zed.y(q, zed.b.keySet());
                zed.y(q, zed.c.keySet());
                zed.y(q, zed.d.keySet());
                return;
            default:
                zed.y(i + "/", zed.b.keySet());
                for (wed wedVar : zed.a.values()) {
                    if (wedVar.b == i && wedVar.x.isEmpty() && (ffdVar = wedVar.v) != null) {
                        ffdVar.n();
                        ffdVar.f = null;
                        ffdVar.h = 0;
                        ffdVar.j = 0;
                        ffdVar.k = false;
                    }
                }
                return;
        }
    }
}
