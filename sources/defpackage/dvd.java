package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class dvd extends TLObject {
    public byte[] body;
    public String destination;
    public long value;

    @Override
    public final String getName() {
        return "walletStakingPrepared";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.destination = inputSerializedData.readString(z);
        this.value = inputSerializedData.readInt64(z);
        this.body = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1050820527);
        outputSerializedData.writeString(this.destination);
        outputSerializedData.writeInt64(this.value);
        outputSerializedData.writeByteArray(this.body);
    }
}
