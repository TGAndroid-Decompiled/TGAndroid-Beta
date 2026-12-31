package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class dad extends TLObject {
    public String address;
    public long balance;
    private int flags;
    public byte[] public_key;
    public byte[] state_init;

    @Override
    public final String getName() {
        return "userWallet";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.address = inputSerializedData.readString(z);
        this.balance = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.public_key = inputSerializedData.readByteArray(z);
            this.state_init = inputSerializedData.readByteArray(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1162684215);
        int i = this.flags;
        if (this.public_key != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.address);
        outputSerializedData.writeInt64(this.balance);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeByteArray(this.public_key);
            outputSerializedData.writeByteArray(this.state_init);
        }
    }
}
