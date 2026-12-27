package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tgd extends TLMethod {
    public byte[] block;
    public TLRPC.InputGroupCall call;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "phone.sendConferenceCallBroadcast";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-965732096);
        this.call.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.block);
    }
}
