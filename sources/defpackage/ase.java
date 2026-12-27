package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ase implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public ase(Object obj, Object obj2, byte b) {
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
                ((VoIPService) obj2).lambda$startGroupCheckShortpoll$67((nfd) obj, tLObject, tL_error);
                return;
            case 1:
                ((VoIPService) obj2).lambda$startOutgoingCall$10((byte[]) obj, tLObject, tL_error);
                return;
            case 2:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$35((k5) obj, tLObject, tL_error);
                return;
            case 3:
                an.h3(new ose((r2f) obj2, tLObject, (q2f) obj, tL_error, (byte) 9));
                return;
            default:
                an.h3(new lse((e3f) obj2, (int[]) obj, (byte) 26));
                return;
        }
    }
}
