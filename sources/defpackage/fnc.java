package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class fnc extends dnc {
    @Override
    public final String getName() {
        return "peerColor";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.color = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.background_emoji_id = inputSerializedData.readInt64(z);
        }
        if (!TLObject.hasFlag(this.flags, 1)) {
            this.color = -1;
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1253352753);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.color);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt64(this.background_emoji_id);
        }
    }
}
