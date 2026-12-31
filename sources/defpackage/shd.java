package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class shd extends qhd {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z) & (-3);
        this.title = toe.a(inputSerializedData.readString(z));
        if (TLObject.hasFlag(this.flags, 1)) {
            this.emoticon = inputSerializedData.readString(z);
        }
        this.peers = Vector.deserialize(inputSerializedData, new u27((byte) 26), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }
}
