package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class nrb extends TLObject {
    public boolean background_query;
    public boolean can_query;
    public String chat_data;
    private int flags;
    public byte[] payload;
    public String public_data;
    public long public_data_hash;

    @Override
    public final String getName() {
        return "botProfileWidget";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.can_query = TLObject.hasFlag(readInt32, 1);
        this.background_query = TLObject.hasFlag(this.flags, 2);
        this.payload = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.public_data = inputSerializedData.readString(z);
            this.public_data_hash = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.chat_data = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(2082111522);
        boolean z2 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.can_query);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.background_query);
        this.flags = flag2;
        if (this.public_data != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z);
        this.flags = flag3;
        if (this.chat_data == null) {
            z2 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 8, z2);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeByteArray(this.payload);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.public_data);
            outputSerializedData.writeInt64(this.public_data_hash);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.chat_data);
        }
    }
}
