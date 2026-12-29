package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class o7c extends c7c {
    public w9c stargift;
    public g8c to_id;

    @Override
    public final String getName() {
        return "inputInvoiceStarGiftTransfer";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stargift = w9c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.to_id = g8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1247763417);
        this.stargift.serializeToStream(outputSerializedData);
        this.to_id.serializeToStream(outputSerializedData);
    }
}
