package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sgd extends TLMethod {
    public TLRPC.InputGroupCall call;
    public TLRPC.InputPeer send_as;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "phone.saveDefaultSendAs";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1097313745);
        this.call.serializeToStream(outputSerializedData);
        this.send_as.serializeToStream(outputSerializedData);
    }
}
