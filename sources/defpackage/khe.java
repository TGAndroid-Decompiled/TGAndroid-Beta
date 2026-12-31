package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class khe extends TLMethod {
    public int flags;
    public int limit;
    public int offset_date;
    public String offset_link;
    public h4c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return cqd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.getConnectedStarRefBots";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1483318611);
        outputSerializedData.writeInt32(this.flags);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.offset_date);
            outputSerializedData.writeString(this.offset_link);
        }
        outputSerializedData.writeInt32(this.limit);
    }
}
