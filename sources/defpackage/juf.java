package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class juf implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public juf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((VoIPService) obj2).lambda$startGroupCheckShortpoll$67((jje) obj, tLObject, jxbVar);
                return;
            case 1:
                ((VoIPService) obj2).lambda$startOutgoingCall$10((byte[]) obj, tLObject, jxbVar);
                return;
            case 2:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$35((l5) obj, tLObject, jxbVar);
                return;
            case 3:
                pm.h3(new ouf((ss7) ((q4g) obj2), tLObject, (Object) ((p4g) obj), jxbVar, (byte) 11));
                return;
            default:
                pm.h3(new d5g((e5g) obj2, (int[]) obj, (byte) 0));
                return;
        }
    }
}
