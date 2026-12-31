package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class ebd extends dbd {
    public static final int constructor = -567037804;

    @Override
    public String getName() {
        return "videoSize";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.type = inputSerializedData.readString(z);
        this.w = inputSerializedData.readInt32(z);
        this.h = inputSerializedData.readInt32(z);
        this.size = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.video_start_ts = inputSerializedData.readDouble(z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-567037804);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.type);
        outputSerializedData.writeInt32(this.w);
        outputSerializedData.writeInt32(this.h);
        outputSerializedData.writeInt32(this.size);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeDouble(this.video_start_ts);
        }
    }
}
