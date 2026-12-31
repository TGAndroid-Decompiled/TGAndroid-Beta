package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class i7d extends a2d {
    public bnc peer;
    public eyc status;

    @Override
    public final String getName() {
        return "updateStarsRevenueStatus";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        eyc eycVar;
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        int readInt32 = inputSerializedData.readInt32(z);
        if (-21080943 != readInt32) {
            eycVar = null;
        } else {
            eycVar = new eyc();
        }
        this.status = (eyc) TLObject.TLdeserialize("starsRevenueStatus", eycVar, inputSerializedData, readInt32, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1518030823);
        this.peer.serializeToStream(outputSerializedData);
        this.status.serializeToStream(outputSerializedData);
    }
}
