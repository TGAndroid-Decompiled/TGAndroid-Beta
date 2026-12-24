package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qzc implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public qzc(Object obj, Object obj2, byte b) {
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
                ((VoIPService) obj2).lambda$startOutgoingCall$10((byte[]) obj, tLObject, tL_error);
                return;
            case 1:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$35((k5) obj, tLObject, tL_error);
                return;
            case 2:
                bm.g3(new wzc((u9d) obj2, tLObject, (t9d) obj, tL_error));
                return;
            default:
                bm.g3(new c5d((iad) obj2, (int[]) obj, (byte) 10));
                return;
        }
    }
}
