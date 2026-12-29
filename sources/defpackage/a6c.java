package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class a6c extends TLObject {
    public long access_hash;
    public int chat_id;

    @Override
    public final String getName() {
        return "inputEncryptedChat";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt32(z);
        this.access_hash = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-247351839);
        outputSerializedData.writeInt32(this.chat_id);
        outputSerializedData.writeInt64(this.access_hash);
    }
}
