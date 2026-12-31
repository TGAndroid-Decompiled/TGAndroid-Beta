package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class h7d extends a2d {
    public xxc balance;

    @Override
    public final String getName() {
        return "updateStarsBalance";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.balance = xxc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1317053305);
        this.balance.serializeToStream(outputSerializedData);
    }
}
