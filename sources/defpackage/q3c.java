package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class q3c extends v2c {
    public boolean allow_queries;
    public String chat_data;
    public int height;
    public String html;
    public String public_data;
    public boolean shared_widget;
    public int width;

    @Override
    public final String getName() {
        return "inputMediaWidget";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.allow_queries = TLObject.hasFlag(readInt32, 1);
        this.shared_widget = TLObject.hasFlag(this.flags, 2);
        this.width = inputSerializedData.readInt32(z);
        this.height = inputSerializedData.readInt32(z);
        this.html = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.public_data = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.chat_data = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1157021774);
        boolean z2 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.allow_queries);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.shared_widget);
        this.flags = flag2;
        if (this.public_data != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z);
        this.flags = flag3;
        if (this.chat_data == null) {
            z2 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 8, z2);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeInt32(this.width);
        outputSerializedData.writeInt32(this.height);
        outputSerializedData.writeString(this.html);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.public_data);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.chat_data);
        }
    }
}
