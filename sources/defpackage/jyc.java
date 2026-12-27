package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jyc extends TLMethod {
    public TLRPC.InputChannel channel;
    public b4c password;
    public TLRPC.InputUser user_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.editCreator";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1892102881);
        this.channel.serializeToStream(outputSerializedData);
        this.user_id.serializeToStream(outputSerializedData);
        this.password.serializeToStream(outputSerializedData);
    }
}
