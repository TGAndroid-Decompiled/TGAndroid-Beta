package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nyc extends TLMethod {
    public TLRPC.InputChannel channel;
    private int flags;
    public boolean grouped;
    public int id;
    public boolean thread;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_exportedMessageLink.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.exportMessageLink";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-432034325);
        int flag = TLObject.setFlag(this.flags, 1, this.grouped);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.thread);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.channel.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
    }
}
