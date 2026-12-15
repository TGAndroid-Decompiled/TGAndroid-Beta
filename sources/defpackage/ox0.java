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
        boolean z;
        tbd tbdVar;
        byte b = this.a;
        boolean z2 = true;
        int i = this.b;
        switch (b) {
            case 0:
                py6.d0(i).H0(false, true, null);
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
                    zl7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.D1;
                a.F = true;
                a.H = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    lj7.s1(i).c4 = false;
                    return;
                }
                return;
            case 6:
                rv7.f(i).k(29, new Object[0]);
                return;
            case 7:
                int i2 = NotificationRepeat.a;
                px7.l0.b(new dx7(px7.n(i), (byte) 1));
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
                    bg4.g(th, true);
                }
                if (Q0 != null) {
                    Utilities.clearDir(Q0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = lj7.e1().edit();
                    edit.putInt("lastLogsCheckTime", goa.H);
                    edit.apply();
                    return;
                }
                return;
            case 15:
                py6.d0(i).D(5);
                return;
            case 16:
                boolean z3 = goa.a;
                if (i == 1) {
                    z = true;
                } else {
                    z = false;
                }
                goa.C0 = z;
                if (i != 2) {
                    z2 = false;
                }
                goa.D0 = z2;
                lj7.e1().edit().putBoolean("compactMode", goa.C0).putBoolean("agentBubbles", goa.D0).apply();
                cyb.j(false, false);
                rv7.e().k(282, new Object[0]);
                return;
            case 17:
                String q = ds1.q(i, "/");
                nbd.y(q, nbd.b.keySet());
                nbd.y(q, nbd.c.keySet());
                nbd.y(q, nbd.d.keySet());
                return;
            default:
                nbd.y(i + "/", nbd.b.keySet());
                for (kbd kbdVar : nbd.a.values()) {
                    if (kbdVar.b == i && kbdVar.x.isEmpty() && (tbdVar = kbdVar.v) != null) {
                        tbdVar.n();
                        tbdVar.f = null;
                        tbdVar.h = 0;
                        tbdVar.j = 0;
                        tbdVar.k = false;
                    }
                }
                return;
        }
    }
}
