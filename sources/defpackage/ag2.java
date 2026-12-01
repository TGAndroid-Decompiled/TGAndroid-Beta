package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class ag2 implements RequestDelegate {
    public final byte a;

    public ag2(byte b) {
        this.a = b;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                return;
            case 1:
                gl.d3(new jc((byte) 10));
                return;
            case 2:
                gl.d3(new hj1(tL_error, (byte) 1));
                return;
            case 3:
                gl.d3(new nb7(tLObject, (byte) 1));
                return;
            case 4:
                RectF rectF = ProfileActivity.Z6;
                return;
            case 5:
                gl.d3(new jc((byte) 10));
                return;
            case 6:
                gl.d3(new jc((byte) 10));
                return;
            case 7:
                gl.d3(new jc((byte) 10));
                return;
            case 8:
                gl.d3(new jc((byte) 10));
                return;
            case 9:
                gl.d3(new jc((byte) 10));
                return;
            case 10:
                gl.d3(new jc((byte) 10));
                return;
            case 11:
                gl.d3(new jc((byte) 10));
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
