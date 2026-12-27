package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class tgc extends qgc {
    public l2c sign_data;
    public TLRPC.TL_userWallet wallet;

    @Override
    public final String getName() {
        return "widgetQueryTypeSignData";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.wallet = TLRPC.TL_userWallet.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.sign_data = l2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(421545948);
        this.wallet.serializeToStream(outputSerializedData);
        this.sign_data.serializeToStream(outputSerializedData);
    }
}
