package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class quc extends TLObject {
    public int flags;
    public ukc from;
    public String from_name;
    public boolean modified;
    public int story_id;

    public static quc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1205411504 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (quc) TLObject.TLdeserialize("storyFwdHeader", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "storyFwdHeader";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.modified = TLObject.hasFlag(readInt32, 8);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.from = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.from_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.story_id = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1205411504);
        int flag = TLObject.setFlag(this.flags, 8, this.modified);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.from.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.from_name);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.story_id);
        }
    }
}
