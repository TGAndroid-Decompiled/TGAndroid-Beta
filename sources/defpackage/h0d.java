package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class h0d extends e0d {
    public boolean live;

    @Override
    public final String getName() {
        return "storyItemSkipped";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.close_friends = TLObject.hasFlag(readInt32, 256);
        this.live = TLObject.hasFlag(this.flags, 512);
        this.id = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
        this.expire_date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-5388013);
        int flag = TLObject.setFlag(this.flags, 256, this.close_friends);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 512, this.live);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.expire_date);
    }
}
