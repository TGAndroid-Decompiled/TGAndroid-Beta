package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class ovb extends jvb {
    @Override
    public final String getName() {
        return "documentAttributeImageSize";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.w = inputSerializedData.readInt32(z);
        this.h = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1815593308);
        outputSerializedData.writeInt32(this.w);
        outputSerializedData.writeInt32(this.h);
    }
}
