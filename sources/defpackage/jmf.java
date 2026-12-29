package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jmf implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public jmf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((VoIPService) obj2).lambda$startGroupCheckShortpoll$67((iae) obj, tLObject, tL_error);
                return;
            case 1:
                ((VoIPService) obj2).lambda$startOutgoingCall$10((byte[]) obj, tLObject, tL_error);
                return;
            case 2:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$35((j5) obj, tLObject, tL_error);
                return;
            case 3:
                nm.h3(new tmf((wwf) obj2, tLObject, (vwf) obj, tL_error, (byte) 11));
                return;
            default:
                nm.h3(new jxf((kxf) obj2, (int[]) obj, (byte) 0));
                return;
        }
    }
}
