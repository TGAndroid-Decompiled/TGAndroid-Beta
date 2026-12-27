package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class hoc extends goc {
    public TLRPC.Updates updates;

    @Override
    public final String getName() {
        return "payments.paymentResult";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.updates = TLRPC.Updates.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1314881805);
        this.updates.serializeToStream(outputSerializedData);
    }
}
