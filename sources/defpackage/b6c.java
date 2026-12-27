package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class b6c extends TLObject {
    public String country;
    public int nearest_dc;
    public int this_dc;

    @Override
    public final String getName() {
        return "nearestDc";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.country = inputSerializedData.readString(z);
        this.this_dc = inputSerializedData.readInt32(z);
        this.nearest_dc = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1910892683);
        outputSerializedData.writeString(this.country);
        outputSerializedData.writeInt32(this.this_dc);
        outputSerializedData.writeInt32(this.nearest_dc);
    }
}
