package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class jcd extends dcd {
    private int flags;
    public boolean own_profile;

    @Override
    public final String getName() {
        return "walletTransactionPeerTelegramGift";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.own_profile = TLObject.hasFlag(readInt32, 1);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-193817447);
        int flag = TLObject.setFlag(this.flags, 1, this.own_profile);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
    }
}
