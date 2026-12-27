package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class i7c extends TLObject {
    public int count;
    public String shortcut;
    public int shortcut_id;
    public int top_message;

    public static i7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (110563371 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (i7c) TLObject.TLdeserialize("quickReply", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "quickReply";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.shortcut_id = inputSerializedData.readInt32(z);
        this.shortcut = inputSerializedData.readString(z);
        this.top_message = inputSerializedData.readInt32(z);
        this.count = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(110563371);
        outputSerializedData.writeInt32(this.shortcut_id);
        outputSerializedData.writeString(this.shortcut);
        outputSerializedData.writeInt32(this.top_message);
        outputSerializedData.writeInt32(this.count);
    }
}
