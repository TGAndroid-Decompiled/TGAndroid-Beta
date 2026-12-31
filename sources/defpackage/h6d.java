package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class h6d extends a2d {
    public long channel_id;
    private int flags;
    public int folder_id;
    public int max_id;
    public int pts;
    public int still_unread_count;

    @Override
    public final String getName() {
        return "updateReadChannelInbox";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.folder_id = inputSerializedData.readInt32(z);
        }
        this.channel_id = inputSerializedData.readInt64(z);
        this.max_id = inputSerializedData.readInt32(z);
        this.still_unread_count = inputSerializedData.readInt32(z);
        this.pts = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1842450928);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.folder_id);
        }
        outputSerializedData.writeInt64(this.channel_id);
        outputSerializedData.writeInt32(this.max_id);
        outputSerializedData.writeInt32(this.still_unread_count);
        outputSerializedData.writeInt32(this.pts);
    }
}
