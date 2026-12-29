package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class bg1 implements RequestDelegate {
    public final byte a;

    public bg1(byte b) {
        this.a = b;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                Paint paint = ng1.L;
                return;
            case 1:
                int i = nb2.m3;
                return;
            case 2:
                return;
            case 3:
                nm.h3(new sd((byte) 10));
                return;
            case 4:
                nm.h3(new kk1(tL_error, (byte) 1));
                return;
            case 5:
                nm.h3(new ah7(tLObject, (byte) 1));
                return;
            case 6:
                RectF rectF = ProfileActivity.o7;
                return;
            case 7:
                nm.h3(new sd((byte) 10));
                return;
            case 8:
                nm.h3(new sd((byte) 10));
                return;
            case 9:
                nm.h3(new sd((byte) 10));
                return;
            case 10:
                nm.h3(new sd((byte) 10));
                return;
            case 11:
                nm.h3(new sd((byte) 10));
                return;
            case 12:
                nm.h3(new sd((byte) 10));
                return;
            case 13:
                nm.h3(new sd((byte) 10));
                return;
            case 14:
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
