package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class hyc extends zsc {
    public cic peer;
    public pqc status;

    @Override
    public final String getName() {
        return "updateStarsRevenueStatus";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        pqc pqcVar;
        this.peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        int readInt32 = inputSerializedData.readInt32(z);
        if (-21080943 != readInt32) {
            pqcVar = null;
        } else {
            pqcVar = new pqc();
        }
        this.status = (pqc) TLObject.TLdeserialize("starsRevenueStatus", pqcVar, inputSerializedData, readInt32, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1518030823);
        this.peer.serializeToStream(outputSerializedData);
        this.status.serializeToStream(outputSerializedData);
    }
}
