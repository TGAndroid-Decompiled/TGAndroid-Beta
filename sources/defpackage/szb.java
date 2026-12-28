package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class szb extends qzb {
    public long random_id;

    @Override
    public final String getName() {
        return "encryptedMessageService";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.random_id = inputSerializedData.readInt64(z);
        this.chat_id = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
        this.bytes = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(594758406);
        outputSerializedData.writeInt64(this.random_id);
        outputSerializedData.writeInt32(this.chat_id);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeByteArray(this.bytes);
    }
}
