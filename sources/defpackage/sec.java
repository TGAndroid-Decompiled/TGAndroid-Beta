package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class sec extends ibc {
    @Override
    public final String getName() {
        return "messageActionSuggestProfilePhoto";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1474192222);
        this.photo.serializeToStream(outputSerializedData);
    }
}
