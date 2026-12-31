package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class lle extends TLMethod {
    public int id;
    public int limit;
    public String offset;
    public h4c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        usd usdVar;
        if (-1828487648 != i) {
            usdVar = null;
        } else {
            usdVar = new usd();
        }
        return (usd) TLObject.TLdeserialize("stats.publicForwards", usdVar, inputSerializedData, i, z);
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
