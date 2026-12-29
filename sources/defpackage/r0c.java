package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class r0c extends g0c {
    @Override
    public final String getName() {
        return "dialogCommunity";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.pinned = TLObject.hasFlag(readInt32, 4);
        this.community_id = inputSerializedData.readInt64(z);
        this.notify_settings = zkc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-141948557);
        int flag = TLObject.setFlag(this.flags, 4, this.pinned);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.community_id);
        this.notify_settings.serializeToStream(outputSerializedData);
    }
}
