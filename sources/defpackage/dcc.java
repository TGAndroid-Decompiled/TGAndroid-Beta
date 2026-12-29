package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class dcc extends TLObject {
    public ndc coordinates;
    public String nft_address;

    @Override
    public final String getName() {
        return "inputWalletCardSticker";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = ndc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.nft_address = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1474250151);
        this.coordinates.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.nft_address);
    }
}
