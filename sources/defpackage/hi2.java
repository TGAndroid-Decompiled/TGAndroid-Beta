package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class hi2 implements RequestDelegate {
    public final byte a;

    public hi2(byte b) {
        this.a = b;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                return;
            case 1:
                cm.f3(new vc((byte) 10));
                return;
            case 2:
                cm.f3(new cl1(tL_error, (byte) 1));
                return;
            case 3:
                cm.f3(new rk7(tLObject, (byte) 1));
                return;
            case 4:
                RectF rectF = ProfileActivity.v7;
                return;
            case 5:
                cm.f3(new vc((byte) 10));
                return;
            case 6:
                cm.f3(new vc((byte) 10));
                return;
            case 7:
                cm.f3(new vc((byte) 10));
                return;
            case 8:
                cm.f3(new vc((byte) 10));
                return;
            case 9:
                cm.f3(new vc((byte) 10));
                return;
            case 10:
                cm.f3(new vc((byte) 10));
                return;
            case 11:
                cm.f3(new vc((byte) 10));
                return;
            case 12:
                VoIPService.lambda$createGroupInstance$71(tLObject, tL_error);
                return;
            default:
                VoIPService.lambda$callFailed$111(tLObject, tL_error);
                return;
        }
    }

    private final void a(TLObject tLObject, TLRPC.TL_error tL_error) {
    }
}
