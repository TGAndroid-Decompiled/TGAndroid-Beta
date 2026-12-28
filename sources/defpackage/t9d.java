package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class t9d extends s9d {
    @Override
    public final String getName() {
        return "help.timezonesList";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.timezones = Vector.deserialize(inputSerializedData, new y6d((byte) 16), z);
        this.hash = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2071260529);
        Vector.serialize(outputSerializedData, this.timezones);
        outputSerializedData.writeInt32(this.hash);
    }
}
