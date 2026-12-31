package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class sdd extends pdd {
    public nub sign_data;
    public dad wallet;

    @Override
    public final String getName() {
        return "widgetQueryTypeSignData";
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
        this.sign_data = nub.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(421545948);
        this.wallet.serializeToStream(outputSerializedData);
        this.sign_data.serializeToStream(outputSerializedData);
    }
}
