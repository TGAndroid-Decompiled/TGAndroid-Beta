package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class gyc extends TLObject {
    public long amount;
    public int period;

    public static gyc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (88173912 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (gyc) TLObject.TLdeserialize("starsSubscriptionPricing", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "starsSubscriptionPricing";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.period = inputSerializedData.readInt32(z);
        this.amount = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(88173912);
        outputSerializedData.writeInt32(this.period);
        outputSerializedData.writeInt64(this.amount);
    }
}
