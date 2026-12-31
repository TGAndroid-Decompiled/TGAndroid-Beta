package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class krd extends TLObject {
    public ArrayList<hwc> attributes;

    @Override
    public final String getName() {
        return "payments.starGiftUpgradeAttributes";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 18), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1187439471);
        Vector.serialize(outputSerializedData, this.attributes);
    }
}
