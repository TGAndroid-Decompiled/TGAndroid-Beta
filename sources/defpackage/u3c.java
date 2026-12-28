package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class u3c extends q3c {
    public h4c call;
    public int flags;
    public int scale;
    public long time_ms;
    public int video_channel;
    public int video_quality;

    @Override
    public final String getName() {
        return "inputGroupCallStream";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.call = h4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.time_ms = inputSerializedData.readInt64(z);
        this.scale = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.video_channel = inputSerializedData.readInt32(z);
            this.video_quality = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(93890858);
        outputSerializedData.writeInt32(this.flags);
        this.call.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.time_ms);
        outputSerializedData.writeInt32(this.scale);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.video_channel);
            outputSerializedData.writeInt32(this.video_quality);
        }
    }
}
