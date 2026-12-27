package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class iec extends x9c {
    public int filter_id;
    private int flags;
    public h3c max_position;
    public int unread_count;
    public int unread_muted_count;

    @Override
    public final String getName() {
        return "updateReadFeed";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.filter_id = inputSerializedData.readInt32(z);
        this.max_position = h3c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.unread_count = inputSerializedData.readInt32(z);
            this.unread_muted_count = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1951948721);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.filter_id);
        this.max_position.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.unread_count);
            outputSerializedData.writeInt32(this.unread_muted_count);
        }
    }
}
