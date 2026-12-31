package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class syd extends TLMethod {
    public boolean active;
    public String username;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new ctd((byte) 14));
    }

    @Override
    public final String getName() {
        return "account.toggleUsername";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1490465654);
        outputSerializedData.writeString(this.username);
        outputSerializedData.writeBool(this.active);
    }
}
