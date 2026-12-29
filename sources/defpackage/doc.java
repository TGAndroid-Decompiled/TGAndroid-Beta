package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class doc extends TLObject {
    public int flags;
    public boolean live;
    public int max_id;

    public static doc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1897752877 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (doc) TLObject.TLdeserialize("recentStory", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "recentStory";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.live = TLObject.hasFlag(readInt32, 1);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.max_id = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1897752877);
        int flag = TLObject.setFlag(this.flags, 1, this.live);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.max_id);
        }
    }
}
