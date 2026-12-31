package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class iac extends gac {
    public int boosts;

    @Override
    public final String getName() {
        return "messageActionBoostApply";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.boosts = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-872240531);
        outputSerializedData.writeInt32(this.boosts);
    }
}
