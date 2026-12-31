package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class aie extends TLMethod {
    public long gift_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1038213101 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.sample_attributes = new ArrayList<>();
            tLObject2.prices = new ArrayList<>();
            tLObject2.next_prices = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (lrd) TLObject.TLdeserialize("payments.starGiftUpgradePreview", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.getStarGiftUpgradePreview";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1667580751);
        outputSerializedData.writeInt64(this.gift_id);
    }
}
