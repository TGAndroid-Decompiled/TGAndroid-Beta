package defpackage;

import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;
public final class kx0 implements RequestDelegate {
    public final byte a;
    public final int b;

    public kx0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                pm.h3(new lx0(i, (byte) 0));
                return;
            case 1:
                String str = LaunchActivity.I1;
                pm.h3(new r46(tLObject, i, (byte) 0));
                return;
            case 2:
                String str2 = LaunchActivity.I1;
                pm.h3(new r46(tLObject, i, (byte) 1));
                return;
            case 3:
                if (tLObject instanceof ayb) {
                    ir7.a(i, (ayb) tLObject);
                    return;
                }
                return;
            case 4:
                if (tLObject instanceof ayb) {
                    ir7.a(i, (ayb) tLObject);
                    return;
                }
                return;
            case 5:
                OpusDred.lambda$download$8(i, tLObject, jxbVar);
                return;
            case 6:
                pm.h3(new r46(i, tLObject));
                return;
            case 7:
                VoIPGroupNotification.lambda$decline$3(i, tLObject, jxbVar);
                return;
            case 8:
                if (tLObject instanceof l8d) {
                    gg7.w1(i).d4((l8d) tLObject, false);
                    return;
                }
                return;
            default:
                VoIPPreNotificationService.lambda$decline$4(i, tLObject, jxbVar);
                return;
        }
    }
}
