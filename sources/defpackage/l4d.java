package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class l4d extends a2d {
    public c2c call;
    public byte[] encrypted_message;
    public bnc from_id;

    @Override
    public final String getName() {
        return "updateGroupCallEncryptedMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = c2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.encrypted_message = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-917002394);
        this.call.serializeToStream(outputSerializedData);
        this.from_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.encrypted_message);
    }
}
