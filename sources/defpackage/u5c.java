package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.TwoStepVerificationActivity;
public final class u5c implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public u5c(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                cm.f3(new r9b(tLObject, (h6c) this.b, (i6c) this.c, (TLRPC.TL_theme) this.d));
                return;
            case 1:
                cm.f3(new r9b((mgc) this.b, tLObject, (String) this.c, (ee) this.d, (byte) 16));
                return;
            case 2:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error == null) {
                    Utilities.e.b(new r9b((byte) 20, twoStepVerificationActivity, bArr, bArr2, tLObject));
                    return;
                } else {
                    cm.f3(new nic(twoStepVerificationActivity, tL_error, (byte) 10));
                    return;
                }
            case 3:
                cm.f3(new keb(tLObject, (yuc) this.b, tL_error, (String) this.c, (TLObject) this.d));
                return;
            case 4:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((TL_phone.PhoneCall) this.c, (TL_phone.exportGroupCallInvite) this.d, tLObject, tL_error);
                return;
            case 5:
                VoIPService.lambda$startConferenceGroupCall$52((ArrayList) this.b, (ArrayList) this.c, (n6d) this.d, tLObject, tL_error);
                return;
            default:
                VoIPService.lambda$startConferenceGroupCall$44((ArrayList) this.b, (ArrayList) this.c, (n6d) this.d, tLObject, tL_error);
                return;
        }
    }
}
