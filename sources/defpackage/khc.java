package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class khc extends jhc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = (inputSerializedData.readInt32(z) & (-32737)) | 16;
        this.flags = readInt32;
        this.reply_to_scheduled = TLObject.hasFlag(readInt32, 4);
        this.forum_topic = TLObject.hasFlag(this.flags, 8);
        this.reply_to_msg_id = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reply_to_peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.reply_to_top_id = inputSerializedData.readInt32(z);
        }
        kp9.f(this);
    }
}
