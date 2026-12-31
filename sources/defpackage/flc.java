package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class flc extends wjc {
    public String source;

    @Override
    public final String getName() {
        return "pageBlockMath";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.source = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1493699616);
        outputSerializedData.writeString(this.source);
    }
}
