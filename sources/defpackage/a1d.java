package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class a1d extends rvc {
    public ukc peer;
    public htc status;

    @Override
    public final String getName() {
        return "updateStarsRevenueStatus";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        htc htcVar;
        this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        int readInt32 = inputSerializedData.readInt32(z);
        if (-21080943 != readInt32) {
            htcVar = null;
        } else {
            htcVar = new htc();
        }
        this.status = (htc) TLObject.TLdeserialize("starsRevenueStatus", htcVar, inputSerializedData, readInt32, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1518030823);
        this.peer.serializeToStream(outputSerializedData);
        this.status.serializeToStream(outputSerializedData);
    }
}
