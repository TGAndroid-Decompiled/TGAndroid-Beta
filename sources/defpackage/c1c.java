package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class c1c extends b1c {
    public final byte a;

    public c1c(byte b) {
        this.a = b;
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-113);
                this.flags = readInt32;
                this.round_message = TLObject.hasFlag(readInt32, 1);
                this.supports_streaming = TLObject.hasFlag(this.flags, 2);
                this.nosound = TLObject.hasFlag(this.flags, 8);
                this.duration = inputSerializedData.readDouble(z);
                this.w = inputSerializedData.readInt32(z);
                this.h = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.preload_prefix_size = inputSerializedData.readInt32(z);
                    return;
                }
                return;
            case 1:
                int readInt322 = inputSerializedData.readInt32(z) & (-97);
                this.flags = readInt322;
                this.round_message = TLObject.hasFlag(readInt322, 1);
                this.supports_streaming = TLObject.hasFlag(this.flags, 2);
                this.nosound = TLObject.hasFlag(this.flags, 8);
                this.duration = inputSerializedData.readDouble(z);
                this.w = inputSerializedData.readInt32(z);
                this.h = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.preload_prefix_size = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.video_start_ts = inputSerializedData.readDouble(z);
                    return;
                }
                return;
            default:
                int readInt323 = inputSerializedData.readInt32(z) & (-65);
                this.flags = readInt323;
                this.round_message = TLObject.hasFlag(readInt323, 1);
                this.supports_streaming = TLObject.hasFlag(this.flags, 2);
                this.nosound = TLObject.hasFlag(this.flags, 8);
                this.duration = inputSerializedData.readDouble(z);
                this.w = inputSerializedData.readInt32(z);
                this.h = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.preload_prefix_size = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.video_start_ts = inputSerializedData.readDouble(z);
                }
                if (TLObject.hasFlag(this.flags, 32)) {
                    this.video_codec = inputSerializedData.readString(z);
                    return;
                }
                return;
        }
    }
}
