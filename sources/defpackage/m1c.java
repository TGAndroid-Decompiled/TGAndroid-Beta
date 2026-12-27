package defpackage;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
public enum m1c implements TLEnum {
    attachMenuPeerTypeBotPM(-1020528102),
    attachMenuPeerTypeBroadcast(2080104188),
    attachMenuPeerTypeChat(84480319),
    attachMenuPeerTypePM(-247016673),
    attachMenuPeerTypeSameBotPM(2104224014);
    
    private final int constructor;

    m1c(int i) {
        this.constructor = i;
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
