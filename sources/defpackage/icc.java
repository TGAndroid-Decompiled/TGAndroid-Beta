package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class icc extends x9c {
    public TLRPC.InputGroupCall call;
    public byte[] encrypted_message;
    public TLRPC.Peer from_id;

    @Override
    public final String getName() {
        return "updateGroupCallEncryptedMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = TLRPC.InputGroupCall.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.from_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
