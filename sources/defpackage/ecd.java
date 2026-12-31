package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class ecd extends dcd {
    private int flags;

    @Override
    public final String getName() {
        return "walletTransactionPeerAddress";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.address = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.domain = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(103596476);
        int i = this.flags;
        if (this.domain != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.address);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.domain);
        }
    }
}
