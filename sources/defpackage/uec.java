package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class uec extends ibc {
    public boolean payer_initiated;

    @Override
    public final String getName() {
        return "messageActionSuggestedPostRefund";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.payer_initiated = TLObject.hasFlag(readInt32, 1);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1777932024);
        int flag = TLObject.setFlag(this.flags, 1, this.payer_initiated);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
    }
}
