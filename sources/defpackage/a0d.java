package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class a0d extends yzc {
    public final byte a;

    public a0d(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                return;
            default:
                this.count = 0;
                this.hash = 0;
                return;
        }
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.id = inputSerializedData.readInt64(z);
                this.access_hash = inputSerializedData.readInt64(z);
                this.title = inputSerializedData.readString(z);
                this.short_name = inputSerializedData.readString(z);
                soe.a(this);
                return;
            default:
                int readInt32 = inputSerializedData.readInt32(z) & (-3985);
                this.flags = readInt32;
                this.archived = TLObject.hasFlag(readInt32, 2);
                this.official = TLObject.hasFlag(this.flags, 4);
                this.masks = TLObject.hasFlag(this.flags, 8);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.installed_date = inputSerializedData.readInt32(z);
                }
                this.id = inputSerializedData.readInt64(z);
                this.access_hash = inputSerializedData.readInt64(z);
                this.title = inputSerializedData.readString(z);
                this.short_name = inputSerializedData.readString(z);
                this.count = inputSerializedData.readInt32(z);
                this.hash = inputSerializedData.readInt32(z);
                soe.a(this);
                return;
        }
    }
}
