package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class rdd extends pdd {
    public String msg_hash;
    public dad wallet;

    @Override
    public final String getName() {
        return "widgetQueryTypeSentTransaction";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        if (1162684215 != readInt32) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        this.wallet = (dad) TLObject.TLdeserialize("userWallet", tLObject, inputSerializedData, readInt32, z);
        this.msg_hash = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-12897356);
        this.wallet.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.msg_hash);
    }
}
