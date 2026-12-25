package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
public final class h7d implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public h7d(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((VoIPService) obj3).lambda$startConferenceGroupCall$48((TL_phone.PhoneCall) obj2, (TLMethod_phone_exportGroupCallInvite) obj, tLObject, tL_error);
                return;
            case 1:
                VoIPService.lambda$startConferenceGroupCall$52((ArrayList) obj3, (ArrayList) obj2, (m7d) obj, tLObject, tL_error);
                return;
            default:
                VoIPService.lambda$startConferenceGroupCall$44((ArrayList) obj3, (ArrayList) obj2, (m7d) obj, tLObject, tL_error);
                return;
        }
    }
}
