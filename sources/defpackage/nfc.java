package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class nfc extends mfc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-5);
        this.flags = readInt32;
        this.comment_encrypted = TLObject.hasFlag(readInt32, 2);
        this.amount = inputSerializedData.readInt64(z);
        this.peer_address = inputSerializedData.readString(z);
        this.transaction_id = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.comment = inputSerializedData.readString(z);
        }
    }
}
