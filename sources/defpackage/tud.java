package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class tud extends TLObject {
    private int flags;
    public boolean has_balance;
    public String url;

    @Override
    public final String getName() {
        return "wallet.existingBalance";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.has_balance = TLObject.hasFlag(readInt32, 1);
        this.url = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1108800883);
        int flag = TLObject.setFlag(this.flags, 1, this.has_balance);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.url);
    }
}
