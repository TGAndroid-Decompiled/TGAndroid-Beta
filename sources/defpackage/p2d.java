package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class p2d extends j2d {
    @Override
    public final String getName() {
        return "webPagePending";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.url = inputSerializedData.readString(z);
        }
        this.date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1328464313);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt64(this.id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.url);
        }
        outputSerializedData.writeInt32(this.date);
    }
}
