package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class mxb extends lxb {
    public final byte b;

    public mxb() {
        super((byte) 1);
        this.b = (byte) 0;
        this.admin_id = 0L;
        this.date = 0;
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.b) {
            case 0:
                this.link = inputSerializedData.readString(z);
                return;
            case 1:
                int readInt32 = inputSerializedData.readInt32(z) & (-1985);
                this.flags = readInt32;
                this.revoked = TLObject.hasFlag(readInt32, 1);
                this.permanent = TLObject.hasFlag(this.flags, 32);
                this.link = inputSerializedData.readString(z);
                this.admin_id = inputSerializedData.readInt32(z);
                this.date = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.start_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.expire_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.usage_limit = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.usage = inputSerializedData.readInt32(z);
                    return;
                }
                return;
            case 2:
                int readInt322 = inputSerializedData.readInt32(z) & (-1985);
                this.flags = readInt322;
                this.revoked = TLObject.hasFlag(readInt322, 1);
                this.permanent = TLObject.hasFlag(this.flags, 32);
                this.link = inputSerializedData.readString(z);
                this.admin_id = inputSerializedData.readInt64(z);
                this.date = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.start_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.expire_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.usage_limit = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.usage = inputSerializedData.readInt32(z);
                    return;
                }
                return;
            default:
                int readInt323 = inputSerializedData.readInt32(z) & (-1537);
                this.flags = readInt323;
                this.revoked = TLObject.hasFlag(readInt323, 1);
                this.permanent = TLObject.hasFlag(this.flags, 32);
                this.request_needed = TLObject.hasFlag(this.flags, 64);
                this.link = inputSerializedData.readString(z);
                this.admin_id = inputSerializedData.readInt64(z);
                this.date = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.start_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.expire_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.usage_limit = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.usage = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 128)) {
                    this.requested = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.title = inputSerializedData.readString(z);
                    return;
                }
                return;
        }
    }

    public mxb(byte b) {
        super((byte) 1);
        this.b = b;
    }
}
