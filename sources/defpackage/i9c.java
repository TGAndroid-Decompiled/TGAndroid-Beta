package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class i9c extends TLObject {
    public long amount;
    public String label;

    public static i9c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-886477832 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (i9c) TLObject.TLdeserialize("labeledPrice", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "labeledPrice";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.label = inputSerializedData.readString(z);
        this.amount = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-886477832);
        outputSerializedData.writeString(this.label);
        outputSerializedData.writeInt64(this.amount);
    }
}
