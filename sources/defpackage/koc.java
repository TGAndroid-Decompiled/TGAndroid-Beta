package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class koc extends znc {
    public int duration;
    private int flags;

    @Override
    public final String getName() {
        return "phoneCallDiscarded";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.need_rating = TLObject.hasFlag(readInt32, 4);
        this.need_debug = TLObject.hasFlag(this.flags, 8);
        this.video = TLObject.hasFlag(this.flags, 64);
        this.id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reason = aoc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.duration = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1355435489);
        int flag = TLObject.setFlag(this.flags, 4, this.need_rating);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.need_debug);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 64, this.video);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeInt64(this.id);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reason.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.duration);
        }
    }
}
