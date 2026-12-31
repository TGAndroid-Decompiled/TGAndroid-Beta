package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class hfc extends gfc {
    public mfc media;

    @Override
    public final String getName() {
        return "messageExtendedMedia";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.media = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-297296796);
        this.media.serializeToStream(outputSerializedData);
    }
}
