package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class u4c extends l4c {
    public f7c stargift;

    @Override
    public final String getName() {
        return "inputInvoiceStarGiftDropOriginalDetails";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stargift = f7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(153344209);
        this.stargift.serializeToStream(outputSerializedData);
    }
}
