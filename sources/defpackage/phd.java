package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class phd extends TLMethod {
    public int id;
    public int limit;
    public String offset;
    public TLRPC.InputPeer peer;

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
        return "stats.getStoryPublicForwards";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1505526026);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
