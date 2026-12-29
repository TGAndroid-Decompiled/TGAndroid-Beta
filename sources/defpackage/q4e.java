package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class q4e extends TLMethod {
    public a6c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new akd((byte) 13));
    }

    @Override
    public final String getName() {
        return "messages.reportEncryptedSpam";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1259113487);
        this.peer.serializeToStream(outputSerializedData);
    }
}
