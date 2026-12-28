package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
public final class ayc extends zsc {
    private int flags;
    public boolean gasless;
    public String msg_hash;
    public TL_wallet.walletTransaction transaction;

    @Override
    public final String getName() {
        return "updateSentWalletTransaction";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.gasless = TLObject.hasFlag(readInt32, 1);
        this.msg_hash = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.transaction = TL_wallet.walletTransaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1320989366);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.gasless);
        this.flags = flag;
        if (this.transaction == null) {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 2, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.msg_hash);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.transaction.serializeToStream(outputSerializedData);
        }
    }
}
