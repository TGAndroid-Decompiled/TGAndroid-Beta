package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class lkd extends jkd {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = (inputSerializedData.readInt32(z) & (-17)) | 8;
        this.flags = readInt32;
        this.proxy = TLObject.hasFlag(readInt32, 1);
        this.expires = inputSerializedData.readInt32(z);
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.psa_type = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.psa_message = inputSerializedData.readString(z);
        }
    }
}
