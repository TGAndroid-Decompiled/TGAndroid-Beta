package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class skc extends pkc {
    public final byte a;

    public skc(byte b) {
        this.a = b;
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = (inputSerializedData.readInt32(z) & (-17)) | 32;
                this.flags = readInt32;
                this.full_width = TLObject.hasFlag(readInt32, 1);
                this.allow_scrolling = TLObject.hasFlag(this.flags, 8);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.url = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.html = inputSerializedData.readString(z);
                }
                this.w = inputSerializedData.readInt32(z);
                this.h = inputSerializedData.readInt32(z);
                this.caption = qbi.a(urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
                return;
            default:
                int readInt322 = inputSerializedData.readInt32(z) | 32;
                this.flags = readInt322;
                this.full_width = TLObject.hasFlag(readInt322, 1);
                this.allow_scrolling = TLObject.hasFlag(this.flags, 8);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.url = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.html = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.poster_photo_id = inputSerializedData.readInt64(z);
                }
                this.w = inputSerializedData.readInt32(z);
                this.h = inputSerializedData.readInt32(z);
                this.caption = qbi.a(urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
                return;
        }
    }
}
