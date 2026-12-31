package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class mcd extends TLObject {
    public static final int a = 0;
    public String address;
    private int flags;
    public byte[] public_key;
    public long user_id;

    @Override
    public final String getName() {
        return "walletUserAddress";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.user_id = inputSerializedData.readInt64(z);
        }
        this.address = inputSerializedData.readString(z);
        this.public_key = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-25628980);
        int i = this.flags;
        if (this.user_id != 0) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.user_id);
        }
        outputSerializedData.writeString(this.address);
        outputSerializedData.writeByteArray(this.public_key);
    }
}
