package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class vfd extends TLObject {
    public static final int a = 0;
    private int flags;
    public long icon_emoji_id;
    public String id;
    public String key_url;
    public boolean models_searchable;
    public String title;
    public String vendor;

    @Override
    public final String getName() {
        return "agentProvider";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.models_searchable = TLObject.hasFlag(readInt32, 1);
        this.id = inputSerializedData.readString(z);
        this.title = inputSerializedData.readString(z);
        this.vendor = inputSerializedData.readString(z);
        this.key_url = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.icon_emoji_id = inputSerializedData.readInt64(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1194491015);
        int flag = TLObject.setFlag(this.flags, 1, this.models_searchable);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.vendor);
        outputSerializedData.writeString(this.key_url);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt64(this.icon_emoji_id);
        }
    }
}
