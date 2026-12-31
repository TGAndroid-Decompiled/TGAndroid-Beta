package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class t9c extends s9c {
    @Override
    public final String getName() {
        return "mediaAreaCoordinates";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.x = inputSerializedData.readDouble(z);
        this.y = inputSerializedData.readDouble(z);
        this.w = inputSerializedData.readDouble(z);
        this.h = inputSerializedData.readDouble(z);
        this.rotation = inputSerializedData.readDouble(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.radius = inputSerializedData.readDouble(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-808853502);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeDouble(this.x);
        outputSerializedData.writeDouble(this.y);
        outputSerializedData.writeDouble(this.w);
        outputSerializedData.writeDouble(this.h);
        outputSerializedData.writeDouble(this.rotation);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeDouble(this.radius);
        }
    }
}
