package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class m7c extends c7c {
    public String hash;
    public g8c peer;

    @Override
    public final String getName() {
        return "inputInvoiceStarGiftPrepaidUpgrade";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = g8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.hash = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1710536520);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.hash);
    }
}
