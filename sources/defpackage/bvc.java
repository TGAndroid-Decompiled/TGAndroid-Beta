package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class bvc extends zsc {
    public TLRPC.EncryptedChat chat;
    public int date;

    @Override
    public final String getName() {
        return "updateEncryption";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat = TLRPC.EncryptedChat.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1264392051);
        this.chat.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
    }
}
