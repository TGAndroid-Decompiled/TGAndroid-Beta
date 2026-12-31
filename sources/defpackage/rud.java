package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class rud extends qud {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-13);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.stickers = Vector.deserialize(inputSerializedData, new ctd((byte) 7), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.bg_nft_item = wud.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.address = inputSerializedData.readString(z);
        this.balance = inputSerializedData.readInt64(z);
    }
}
