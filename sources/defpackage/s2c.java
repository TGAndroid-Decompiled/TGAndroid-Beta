package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class s2c extends g2c {
    public y5c stargift;
    public h4c to_id;

    @Override
    public final String getName() {
        return "inputInvoiceStarGiftTransfer";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stargift = y5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.to_id = h4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1247763417);
        this.stargift.serializeToStream(outputSerializedData);
        this.to_id.serializeToStream(outputSerializedData);
    }
}
