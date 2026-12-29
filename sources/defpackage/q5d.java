package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class q5d extends n5d {
    public d0c sign_data;
    public r3d wallet;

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
        this.wallet = (r3d) TLObject.TLdeserialize("userWallet", tLObject, inputSerializedData, readInt32, z);
        this.sign_data = d0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(421545948);
        this.wallet.serializeToStream(outputSerializedData);
        this.sign_data.serializeToStream(outputSerializedData);
    }
}
