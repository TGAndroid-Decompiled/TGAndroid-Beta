package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class tqc extends TLObject {
    public static final int a = 0;
    public int dc;
    public byte[] public_key;

    @Override
    public final String getName() {
        return "wallet.holderDc";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.dc = inputSerializedData.readInt32(z);
        this.public_key = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-103410961);
        outputSerializedData.writeInt32(this.dc);
        outputSerializedData.writeByteArray(this.public_key);
    }
}
