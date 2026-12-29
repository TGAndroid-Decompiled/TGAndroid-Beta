package defpackage;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
public enum g4c implements TLEnum {
    inlineQueryPeerTypeBotPM(238759180),
    inlineQueryPeerTypeBroadcast(1664413338),
    inlineQueryPeerTypeChat(-681130742),
    inlineQueryPeerTypeMegagroup(1589952067),
    inlineQueryPeerTypePM(-2093215828),
    inlineQueryPeerTypeSameBotPM(813821341);
    
    private final int constructor;

    g4c(int i) {
        this.constructor = i;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return mob.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
