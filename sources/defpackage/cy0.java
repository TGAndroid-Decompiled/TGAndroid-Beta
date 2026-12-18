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
public final class cy0 implements Runnable {
    public final byte a;
    public final int b;

    public cy0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void run() {
        File Q0;
        boolean z;
        hmd hmdVar;
        byte b = this.a;
        boolean z2 = true;
        int i = this.b;
        switch (b) {
            case 0:
                l47.d0(i).H0(false, true, null);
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
                    sr7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.G1;
                a.I = true;
                a.K = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    ep7.s1(i).f4 = false;
                    return;
                }
                return;
            case 6:
                v18.f(i).k(29, new Object[0]);
                return;
            case 7:
                int i2 = NotificationRepeat.a;
                t38.o0.b(new h38(t38.n(i), (byte) 1));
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
                    Q0 = cm.Q0();
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
                if (Q0 != null) {
                    Utilities.clearDir(Q0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = ep7.e1().edit();
                    edit.putInt("lastLogsCheckTime", hwa.H);
                    edit.apply();
                    return;
                }
                return;
            case 15:
                l47.d0(i).D(5);
                return;
            case 16:
                boolean z3 = hwa.a;
                if (i == 1) {
                    z = true;
                } else {
                    z = false;
                }
                hwa.C0 = z;
                if (i != 2) {
                    z2 = false;
                }
                hwa.D0 = z2;
                ep7.e1().edit().putBoolean("compactMode", hwa.C0).putBoolean("agentBubbles", hwa.D0).apply();
                j6c.j(false, false);
                v18.e().k(282, new Object[0]);
                return;
            case 17:
                String o = fr1.o(i, "/");
                amd.y(o, amd.b.keySet());
                amd.y(o, amd.c.keySet());
                amd.y(o, amd.d.keySet());
                return;
            default:
                amd.y(i + "/", amd.b.keySet());
                for (xld xldVar : amd.a.values()) {
                    if (xldVar.b == i && xldVar.x.isEmpty() && (hmdVar = xldVar.v) != null) {
                        hmdVar.n();
                        hmdVar.f = null;
                        hmdVar.h = 0;
                        hmdVar.j = 0;
                        hmdVar.k = false;
                    }
                }
                return;
        }
    }
}
