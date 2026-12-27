package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class syc extends TLMethod {
    public TLRPC.InputChannel channel;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        blc blcVar;
        if (-438840932 != i) {
            blcVar = null;
        } else {
            blcVar = new blc();
        }
        return (blc) TLObject.TLdeserialize("messages.chatFull", blcVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.getFullChannel";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(141781513);
        this.channel.serializeToStream(outputSerializedData);
    }
}
