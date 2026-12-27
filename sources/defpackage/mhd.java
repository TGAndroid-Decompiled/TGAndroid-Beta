package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mhd extends TLMethod {
    public TLRPC.InputChannel channel;
    public int limit;
    public int msg_id;
    public String offset;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        spc spcVar;
        if (-1828487648 != i) {
            spcVar = null;
        } else {
            spcVar = new spc();
        }
        return (spc) TLObject.TLdeserialize("stats.publicForwards", spcVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stats.getMessagePublicForwards";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1595212100);
        this.channel.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
