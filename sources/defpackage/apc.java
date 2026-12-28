package defpackage;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
public enum apc implements TLEnum {
    simMatchStatusMatched(1386872376),
    simMatchStatusNoNumberOnSim(49415304),
    simMatchStatusNoPermission(199010177),
    simMatchStatusNumberMismatch(1682022436),
    simMatchStatusSimMissing(-2102227530),
    simMatchStatusUnsupported(924559884);
    
    private final int constructor;

    apc(int i) {
        this.constructor = i;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return emb.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
