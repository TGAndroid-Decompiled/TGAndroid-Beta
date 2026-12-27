package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
public final class qqc extends TLObject {
    public static final int a = 0;
    public TL_stories.MediaAreaCoordinates coordinates;
    public TL_wallet.nftItem nft;

    @Override
    public final String getName() {
        return "wallet.cardSticker";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = TL_stories.MediaAreaCoordinates.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.nft = TL_wallet.nftItem.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-218035014);
        this.coordinates.serializeToStream(outputSerializedData);
        this.nft.serializeToStream(outputSerializedData);
    }
}
