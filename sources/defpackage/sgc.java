package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class sgc extends qgc {
    public String msg_hash;
    public TLRPC.TL_userWallet wallet;

    @Override
    public final String getName() {
        return "widgetQueryTypeSentTransaction";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.wallet = TLRPC.TL_userWallet.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.msg_hash = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-12897356);
        this.wallet.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.msg_hash);
    }
}
