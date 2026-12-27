package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class l5c extends TLObject {
    public TL_stories.MediaAreaCoordinates coordinates;
    public String nft_address;

    @Override
    public final String getName() {
        return "inputWalletCardSticker";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = TL_stories.MediaAreaCoordinates.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.nft_address = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1474250151);
        this.coordinates.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.nft_address);
    }
}
