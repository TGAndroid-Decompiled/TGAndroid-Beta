package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class r3c extends v2c {
    public String chat_data;
    public long widget_id;

    @Override
    public final String getName() {
        return "inputMediaWidgetId";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.widget_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.chat_data = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(2089114805);
        int i = this.flags;
        if (this.chat_data != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.widget_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.chat_data);
        }
    }
}
