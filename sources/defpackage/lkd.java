package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lkd extends TLMethod {
    public byte[] data_gasless;
    public byte[] data_normal;
    private int flags;
    public String gaslessMessageBodyHash;
    public String normalMessageBodyHash;
    public long random_id;
    public TLRPC.InputUser user_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "wallet.sendTransfer";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-639247902);
        int i = this.flags;
        if (this.data_gasless != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeByteArray(this.data_normal);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeByteArray(this.data_gasless);
        }
        this.user_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.random_id);
    }
}
