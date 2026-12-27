package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class uqc extends TLObject {
    public static final int a = 0;
    public String trait_type;
    public String value;

    @Override
    public final String getName() {
        return "wallet.nftAttribute";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.trait_type = inputSerializedData.readString(z);
        this.value = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1277096206);
        outputSerializedData.writeString(this.trait_type);
        outputSerializedData.writeString(this.value);
    }
}
