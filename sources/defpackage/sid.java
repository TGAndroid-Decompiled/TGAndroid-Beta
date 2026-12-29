package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class sid extends TLObject {
    public ArrayList<btc> next_prices;
    public ArrayList<btc> prices;
    public ArrayList<xrc> sample_attributes;

    @Override
    public final String getName() {
        return "payments.starGiftUpgradePreview";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.sample_attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 12), z);
        this.prices = Vector.deserialize(inputSerializedData, new bgd((byte) 18), z);
        this.next_prices = Vector.deserialize(inputSerializedData, new bgd((byte) 18), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1038213101);
        Vector.serialize(outputSerializedData, this.sample_attributes);
        Vector.serialize(outputSerializedData, this.prices);
        Vector.serialize(outputSerializedData, this.next_prices);
    }
}
