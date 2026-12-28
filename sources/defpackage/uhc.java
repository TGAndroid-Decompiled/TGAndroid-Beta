package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class uhc extends TLObject {
    public static final int a = 0;
    public int date;
    private int flags;
    public String id;
    public int last_usage_date;
    public String name;
    public long software_emoji_id;

    @Override
    public final String getName() {
        return "passkey";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.id = inputSerializedData.readString(z);
        this.name = inputSerializedData.readString(z);
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.software_emoji_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.last_usage_date = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1738457409);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.name);
        outputSerializedData.writeInt32(this.date);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.software_emoji_id);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.last_usage_date);
        }
    }
}
