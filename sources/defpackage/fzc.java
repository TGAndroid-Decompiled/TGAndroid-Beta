package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_stars;
public final class fzc extends rvc {
    public TL_stars.PaidReactionPrivacy privacy;

    @Override
    public final String getName() {
        return "updatePaidReactionPrivacy";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.privacy = TL_stars.PaidReactionPrivacy.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1955438642);
        this.privacy.serializeToStream(outputSerializedData);
    }
}
