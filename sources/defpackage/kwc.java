package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class kwc extends jwc {
    @Override
    public final String getName() {
        return "starGiftAttributeIdBackdrop";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.backdrop_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(520210263);
        outputSerializedData.writeInt32(this.backdrop_id);
    }
}
