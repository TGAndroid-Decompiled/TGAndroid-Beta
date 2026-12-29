package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class fuc extends TLObject {
    public double part;
    public double total;

    @Override
    public final String getName() {
        return "statsPercentValue";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.part = inputSerializedData.readDouble(z);
        this.total = inputSerializedData.readDouble(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-875679776);
        outputSerializedData.writeDouble(this.part);
        outputSerializedData.writeDouble(this.total);
    }
}
